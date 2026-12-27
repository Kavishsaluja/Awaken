package app.awaken.rpg;
import android.service.quicksettings.*;import android.app.*;import android.content.*;import android.os.*;
public class SystemTileService extends TileService {
 public void onStartListening(){super.onStartListening();Tile tile=getQsTile();if(tile==null)return;tile.setLabel("Awaken System");tile.setState(Tile.STATE_ACTIVE);tile.updateTile();}
 public void onClick(){Intent i=new Intent(this,LauncherActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);if(Build.VERSION.SDK_INT>=34)startActivityAndCollapse(PendingIntent.getActivity(this,22,i,PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT));else startActivityAndCollapse(i);}
}
