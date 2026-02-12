package com.siamch.application.patterns.behavioral.command;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class SimpleCommandBus implements CommandBus {
    private final Map<Class<?>, CommandHandler<?, ?>> handlers;

    public SimpleCommandBus(List<CommandHandler<?, ?>> handlers) {
        this.handlers = handlers.stream().collect(Collectors.toMap(CommandHandler::commandType, Function.identity()));
    }

    @SuppressWarnings("unchecked")
    @Override
    public <R, C extends Command<R>> R dispatch(C command) {
        CommandHandler<C, R> handler = (CommandHandler<C, R>) handlers.get(command.getClass());
        if (handler == null) {
            throw new IllegalArgumentException("No handler for command " + command.getClass().getSimpleName());
        }
        return handler.handle(command);
    }
}
