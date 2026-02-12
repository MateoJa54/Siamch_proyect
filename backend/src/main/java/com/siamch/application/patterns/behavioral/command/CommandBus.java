package com.siamch.application.patterns.behavioral.command;

public interface CommandBus {
    <R, C extends Command<R>> R dispatch(C command);
}
