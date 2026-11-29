package custom.NewsOnLogin;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.logging.Logger;
import org.l2jmobius.gameserver.model.events.Containers;
import org.l2jmobius.gameserver.model.events.EventType;
import org.l2jmobius.gameserver.model.events.holders.actor.player.OnPlayerLogin;
import org.l2jmobius.gameserver.model.events.listeners.ConsumerEventListener;
import org.l2jmobius.gameserver.model.script.Script;

/** One shared RSS refresh on login, asynchronous and without player data. */
public class NewsOnLogin extends Script
{
    private final HttpClient client=HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(2)).build();
    private NewsOnLogin()
    {
        refresh();
        Containers.Players().addListener(new ConsumerEventListener(Containers.Players(),
            EventType.ON_PLAYER_LOGIN,(OnPlayerLogin event)->refresh(),this));
        Logger.getLogger(NewsOnLogin.class.getName()).info("NewsOnLogin: shared news refresh enabled; player login never waits for RSS.");
    }
    private void refresh()
    {
        HttpRequest request=HttpRequest.newBuilder(URI.create("http://127.0.0.1:5000/news/refresh"))
            .timeout(Duration.ofSeconds(3)).POST(HttpRequest.BodyPublishers.noBody()).build();
        client.sendAsync(request,HttpResponse.BodyHandlers.discarding()).exceptionally(error->null);
    }
    public static void main(String[] args){new NewsOnLogin();}
}
