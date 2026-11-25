package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v3j extends Handler {
    public final /* synthetic */ byte a = 1;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3j(g7 g7Var, Looper looper) {
        super(looper);
        this.b = g7Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        p9b[] p9bVarArr;
        switch (this.a) {
            case 0:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                g7 g7Var = (g7) this.b;
                while (true) {
                    synchronized (((HashMap) g7Var.c)) {
                        try {
                            size = ((ArrayList) g7Var.e).size();
                            if (size <= 0) {
                                return;
                            }
                            p9bVarArr = new p9b[size];
                            ((ArrayList) g7Var.e).toArray(p9bVarArr);
                            ((ArrayList) g7Var.e).clear();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    for (int i = 0; i < size; i++) {
                        p9b p9bVar = p9bVarArr[i];
                        int size2 = ((ArrayList) p9bVar.d).size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            w3j w3jVar = (w3j) ((ArrayList) p9bVar.d).get(i2);
                            if (!w3jVar.d) {
                                w3jVar.b.onReceive((Context) g7Var.b, (Intent) p9bVar.c);
                            }
                        }
                    }
                }
                break;
            default:
                message.getClass();
                cuu cuuVar = (cuu) ((WeakReference) this.b).get();
                if (cuuVar != null) {
                    int i3 = message.what;
                    if (i3 == 0) {
                        cuuVar.invalidate();
                        return;
                    }
                    if (i3 != 1) {
                        return;
                    }
                    Canvas canvas = cuuVar.m;
                    if (canvas == null) {
                        cuuVar.invalidate();
                    } else {
                        cuuVar.draw(canvas);
                    }
                    sendEmptyMessageDelayed(1, cuuVar.getSettings().q);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ v3j(Looper looper) {
        super(looper);
    }
}
