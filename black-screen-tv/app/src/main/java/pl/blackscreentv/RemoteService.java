package pl.blackscreentv;
import android.accessibilityservice.AccessibilityService;
import android.view.*;
import android.view.accessibility.AccessibilityEvent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.media.AudioManager;
import android.content.*;
import java.util.HashSet;
public class RemoteService extends AccessibilityService {
 View shade; WindowManager wm; AudioManager audio; HashSet<Integer> consumed=new HashSet<>();
 BroadcastReceiver screen=new BroadcastReceiver(){public void onReceive(Context c,Intent i){hide();}};
 protected void onServiceConnected(){wm=(WindowManager)getSystemService(WINDOW_SERVICE);audio=(AudioManager)getSystemService(AUDIO_SERVICE);registerReceiver(screen,new IntentFilter(Intent.ACTION_SCREEN_OFF));}
 void show(){if(shade!=null)return; View v=new View(this);v.setBackgroundColor(Color.BLACK);
 WindowManager.LayoutParams p=new WindowManager.LayoutParams(-1,-1,WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE|WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE|WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN|WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON,PixelFormat.OPAQUE);
 p.screenBrightness=0.01f; try{wm.addView(v,p);shade=v;}catch(RuntimeException e){android.widget.Toast.makeText(this,"Nie można wygasić obrazu",0).show();}}
 void hide(){if(shade!=null){try{wm.removeViewImmediate(shade);}catch(RuntimeException ignored){}shade=null;}}
 void media(int k){audio.dispatchMediaKeyEvent(new KeyEvent(KeyEvent.ACTION_DOWN,k));audio.dispatchMediaKeyEvent(new KeyEvent(KeyEvent.ACTION_UP,k));}
 protected boolean onKeyEvent(KeyEvent e){int k=e.getKeyCode();if(e.getAction()==KeyEvent.ACTION_UP)return consumed.remove(k);
 if(e.getAction()!=KeyEvent.ACTION_DOWN)return false;
 if(k==KeyEvent.KEYCODE_HOME){hide();return false;}
 if(k==KeyEvent.KEYCODE_PROG_BLUE){if(e.getRepeatCount()==0){if(shade==null)show();else hide();}consumed.add(k);return true;}
 if(shade==null)return consumed.contains(k);
 switch(k){case KeyEvent.KEYCODE_BACK:case KeyEvent.KEYCODE_ESCAPE:hide();break;
 case KeyEvent.KEYCODE_DPAD_RIGHT:if(e.getRepeatCount()==0)media(KeyEvent.KEYCODE_MEDIA_NEXT);break;
 case KeyEvent.KEYCODE_DPAD_LEFT:if(e.getRepeatCount()==0)media(KeyEvent.KEYCODE_MEDIA_PREVIOUS);break;
 case KeyEvent.KEYCODE_DPAD_CENTER:case KeyEvent.KEYCODE_ENTER:if(e.getRepeatCount()==0)media(KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE);break;
 case KeyEvent.KEYCODE_DPAD_UP:audio.adjustStreamVolume(AudioManager.STREAM_MUSIC,AudioManager.ADJUST_RAISE,0);break;
 case KeyEvent.KEYCODE_DPAD_DOWN:audio.adjustStreamVolume(AudioManager.STREAM_MUSIC,AudioManager.ADJUST_LOWER,0);break;
 default:return false;}consumed.add(k);return true;}
 public void onAccessibilityEvent(AccessibilityEvent e){if(shade!=null&&e.getPackageName()!=null){String p=e.getPackageName().toString();if(p.contains("launcher")||p.equals("com.android.tv.settings"))hide();}}
 public void onInterrupt(){hide();}
 public void onDestroy(){hide();try{unregisterReceiver(screen);}catch(Exception ignored){}super.onDestroy();}
}