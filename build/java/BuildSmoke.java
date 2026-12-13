package custom.BuildSmoke;
import java.nio.file.*;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.Shutdown;
/** Isolated CI world only. Never shipped in the patch. */
public class BuildSmoke {
 public static void main(String[] args) {
  ThreadPool.schedule(() -> {
   try {
    for(String name:new String[]{"LootPolicySmoke","BuffDurationSmoke","SagaSpawnSmoke","ShotCycleSmoke","SubclassSmoke","SubclassFlowSmoke","ShotFlowSmoke","CustomBotsFlowSmoke","PartyDeathSmoke","Update12Smoke","GmVisibilitySmoke","RecorderFilterSmoke"}) {
     String text=Files.readString(Path.of("log/"+name+".json"));
     if(!text.matches("(?s).*\\\"passed\\\"\\s*:\\s*true.*"))throw new AssertionError(name+": "+text);
    }
    Files.writeString(Path.of("log/BuildSmoke.json"),"{\"passed\":true}");
   } catch(Throwable error) {try {Files.writeString(Path.of("log/BuildSmoke.json"),"{\"passed\":false}");error.printStackTrace();}catch(Exception ignored){}}
   Shutdown.getInstance().startShutdown(null,1,false);
  },60000);
 }
}
