package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.util.debugdrawer.ToolboxActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class muf extends mk1 implements fhe {
    public volatile wh c;
    public final Object d = new Object();
    public boolean e = false;

    public muf() {
        addOnContextAvailableListener(new luf((ToolboxActivity) this, (byte) 3));
    }

    @Override // defpackage.ehe
    public final Object C() {
        return s().C();
    }

    @Override // androidx.activity.ComponentActivity, defpackage.ijf
    public final il20 getDefaultViewModelProviderFactory() {
        return u84.x(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        s().c();
    }

    @Override // defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        s().a();
    }

    public final wh s() {
        if (this.c == null) {
            synchronized (this.d) {
                try {
                    if (this.c == null) {
                        this.c = new wh(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }
}
