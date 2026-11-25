package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.core.app.NotificationManagerCompat;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s9n implements Handler.Callback, ServiceConnection {
    public final Context b;
    public final Handler c;
    public final HashMap d = new HashMap();
    public Set e = new HashSet();

    public s9n(Context context) {
        this.b = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.c = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(r9n r9nVar) {
        boolean z;
        ArrayDeque arrayDeque = r9nVar.d;
        ComponentName componentName = r9nVar.a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + arrayDeque.size() + " queued tasks");
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (r9nVar.b) {
            z = true;
        } else {
            Intent component = new Intent(NotificationManagerCompat.ACTION_BIND_SIDE_CHANNEL).setComponent(componentName);
            Context context = this.b;
            boolean zBindService = context.bindService(component, this, 33);
            r9nVar.b = zBindService;
            if (zBindService) {
                r9nVar.e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z = r9nVar.b;
        }
        if (!z || r9nVar.c == null) {
            c(r9nVar);
            return;
        }
        while (true) {
            t9n t9nVar = (t9n) arrayDeque.peek();
            if (t9nVar == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + t9nVar);
                }
                ((p9n) t9nVar).a(r9nVar.c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        c(r9nVar);
    }

    public final void b(t9n t9nVar) {
        this.c.obtainMessage(0, t9nVar).sendToTarget();
    }

    public final void c(r9n r9nVar) {
        ComponentName componentName = r9nVar.a;
        ArrayDeque arrayDeque = r9nVar.d;
        Handler handler = this.c;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = r9nVar.e;
        int i2 = i + 1;
        r9nVar.e = i2;
        if (i2 <= 6) {
            int i3 = (1 << i) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i3 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i3);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + r9nVar.e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        g7g g7gVar = null;
        Context context = this.b;
        HashMap map = this.d;
        if (i == 0) {
            t9n t9nVar = (t9n) message.obj;
            Set<String> enabledListenerPackages = NotificationManagerCompat.getEnabledListenerPackages(context);
            if (!enabledListenerPackages.equals(this.e)) {
                this.e = enabledListenerPackages;
                List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent().setAction(NotificationManagerCompat.ACTION_BIND_SIDE_CHANNEL), 0);
                HashSet<ComponentName> hashSet = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (enabledListenerPackages.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet) {
                    if (!map.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        map.put(componentName2, new r9n(componentName2));
                    }
                }
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        r9n r9nVar = (r9n) entry.getValue();
                        if (r9nVar.b) {
                            context.unbindService(this);
                            r9nVar.b = false;
                        }
                        r9nVar.c = null;
                        it.remove();
                    }
                }
            }
            for (r9n r9nVar2 : map.values()) {
                r9nVar2.d.add(t9nVar);
                a(r9nVar2);
            }
        } else if (i == 1) {
            q9n q9nVar = (q9n) message.obj;
            ComponentName componentName3 = q9nVar.a;
            IBinder iBinder = q9nVar.b;
            r9n r9nVar3 = (r9n) map.get(componentName3);
            if (r9nVar3 != null) {
                int i2 = f7g.b;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(g7g.w0);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof g7g)) {
                        e7g e7gVar = new e7g();
                        e7gVar.b = iBinder;
                        g7gVar = e7gVar;
                    } else {
                        g7gVar = (g7g) iInterfaceQueryLocalInterface;
                    }
                }
                r9nVar3.c = g7gVar;
                r9nVar3.e = 0;
                a(r9nVar3);
                return true;
            }
        } else if (i == 2) {
            r9n r9nVar4 = (r9n) map.get((ComponentName) message.obj);
            if (r9nVar4 != null) {
                if (r9nVar4.b) {
                    context.unbindService(this);
                    r9nVar4.b = false;
                }
                r9nVar4.c = null;
                return true;
            }
        } else {
            if (i != 3) {
                return false;
            }
            r9n r9nVar5 = (r9n) map.get((ComponentName) message.obj);
            if (r9nVar5 != null) {
                a(r9nVar5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.c.obtainMessage(1, new q9n(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.c.obtainMessage(2, componentName).sendToTarget();
    }
}
