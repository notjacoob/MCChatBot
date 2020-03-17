package github.notjacobdev.discord.events;

import github.notjacobdev.discord.util.Assurance;
import net.dv8tion.jda.api.events.channel.text.TextChannelDeleteEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import javax.annotation.Nonnull;

public class ChannelDeleteListener extends ListenerAdapter {
    public ChannelDeleteListener() {
        DListenerHandler.getInstance().register(this);
    }

    @Override
    public void onTextChannelDelete(@Nonnull TextChannelDeleteEvent event) {
        Assurance.assureChannels();
    }
}
