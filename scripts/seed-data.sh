#!/usr/bin/env bash
set -euo pipefail

API_URL="${API_URL:-http://localhost:8080}"

extract_id() {
  local json="$1"
  if command -v jq >/dev/null 2>&1; then
    echo "$json" | jq -r '.id'
  else
    echo "$json" | sed -n 's/.*"id":"\([^"]*\)".*/\1/p'
  fi
}

create_station() {
  local name="$1"
  local location="$2"
  local strategy="$3"

  local response
  response=$(curl -sS -X POST "$API_URL/api/stations" \
    -H "Content-Type: application/json" \
    -d "{\"name\":\"$name\",\"location\":\"$location\",\"strategyKey\":\"$strategy\"}")

  extract_id "$response"
}

ingest_reading() {
  local station_id="$1"
  local timestamp="$2"
  local ph="$3"
  local temp="$4"
  local turbidity="$5"
  local oxygen="$6"
  local conductivity="$7"
  local tds="$8"
  local chlorine="$9"

  curl -sS -X POST "$API_URL/api/readings" \
    -H "Content-Type: application/json" \
    -d "{
      \"stationId\":\"$station_id\",
      \"timestamp\":\"$timestamp\",
      \"ph\":$ph,
      \"temperature\":$temp,
      \"turbidity\":$turbidity,
      \"dissolvedOxygen\":$oxygen,
      \"conductivity\":$conductivity,
      \"tds\":$tds,
      \"freeChlorine\":$chlorine
    }" >/dev/null
}

main() {
  echo "Seeding SIAM-CH en $API_URL"

  local stations=(
    "Estacion Norte|Rio Aconcagua|THRESHOLD"
    "Estacion Sur|Rio Maipo|THRESHOLD"
    "Estacion Cordillera|Embalse El Yeso|ZSCORE"
    "Estacion Costa|Canal San Carlos|PREDICTIVE"
    "Estacion Centro|Rio Mapocho|THRESHOLD"
  )

  local station_ids=()
  for s in "${stations[@]}"; do
    IFS='|' read -r name location strategy <<< "$s"
    id=$(create_station "$name" "$location" "$strategy")
    station_ids+=("$id")
    echo "- Station creada: $name ($id)"
  done

  echo "Generando lecturas..."
  for station_id in "${station_ids[@]}"; do
    for i in $(seq 1 25); do
      ts=$(date -u -d "-$((120 - i * 4)) minutes" +"%Y-%m-%dT%H:%M:%SZ")

      ph="7.2"
      temp="22.0"
      turbidity="1.8"
      oxygen="6.5"
      conductivity="220"
      tds="160"
      chlorine="0.6"

      # Inyecta anomalías cada cierto intervalo para disparar alertas
      if (( i % 5 == 0 )); then ph="9.3"; fi
      if (( i % 7 == 0 )); then oxygen="3.8"; fi
      if (( i % 9 == 0 )); then turbidity="7.2"; fi
      if (( i % 11 == 0 )); then conductivity="490"; fi

      ingest_reading "$station_id" "$ts" "$ph" "$temp" "$turbidity" "$oxygen" "$conductivity" "$tds" "$chlorine"
    done
  done

  echo "Seed completo. Resumen actual:"
  curl -sS "$API_URL/api/dashboard/summary"
  echo
}

main "$@"
