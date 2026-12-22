package com.emedina.command.spring;

import com.emedina.architecturekernel.command.Command;
import com.emedina.architecturekernel.command.core.CommandBus;
import com.emedina.architecturekernel.command.core.CommandHandler;
import org.springframework.context.annotation.Bean;

/**
 * Implementation of a command bus backed by Spring's registry.
 *
 * @author Enrique Medina Montenegro
 */
public class SpringCommandBus implements CommandBus {

    private final Registry registry;

    /**
     * Creates a new instance with the given registry using constructor-based dependency injection.
     *
     * @param registry a wrapper around Spring's application context
     */
    public SpringCommandBus(final Registry registry) {
        this.registry = registry;
    }

    /**
     * Delegates the handling of the command to the corresponding {@link Bean} from Spring.
     *
     * @param command the command object
     * @param <C>     the type of the command
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C extends Command> void execute(final C command) {
        Class<C> commandClass = (Class<C>) command.getClass();
        CommandHandler<C> commandHandler = this.registry.get(commandClass);
        commandHandler.handle(command);
    }

}
