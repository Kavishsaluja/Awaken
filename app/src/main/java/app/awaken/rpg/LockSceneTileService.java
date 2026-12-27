package app.awaken.rpg;
import android.app.PendingIntent;import android.content.Intent;import android.os.Build;import android.service.quicksettings.*;
/** A user tap is the launch trigger; this tile never runs a background screen watcher. */
public final class LockSceneTileService extends TileService {
 @Override public void onStartListening(){super.onStartListening();Tile tile=getQsTile();if(tile!=null){tile.setLabel("Awaken Lock Scene");tile.setState(Tile.STATE_ACTIVE);tile.updateTile();}}
 @Override public void onClick(){super.onClick();Intent i=new Intent(this,LockSceneActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_SINGLE_TOP);if(Build.VERSION.SDK_INT>=34)startActivityAndCollapse(PendingIntent.getActivity(this,102,i,PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT));else startActivityAndCollapse(i);}
}
