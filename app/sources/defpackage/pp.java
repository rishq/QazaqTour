package defpackage;

import android.os.Handler;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import support.ada.embed.ui.AdaEmbedDialog;
import support.ada.embed.widget.AdaEmbedView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pp implements f8i {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public pp(b4o b4oVar, h4o h4oVar, m7i m7iVar) {
        this.b = (byte) 3;
        this.c = b4oVar;
        this.d = m7iVar;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                op opVar = (op) ((z340) obj2).c;
                if (j7iVar == j7i.ON_RESUME) {
                    v0s v0sVar = opVar.a;
                    dgh[] dghVarArr = op.b;
                    if (((Boolean) v0sVar.getValue(opVar, dghVarArr[0])).booleanValue()) {
                        AdaEmbedView adaEmbedView = ((AdaEmbedDialog) obj).r;
                        if (adaEmbedView == null) {
                            Intrinsics.l("adaView");
                            throw null;
                        }
                        adaEmbedView.a(new ev8(adaEmbedView));
                        opVar.a.setValue(opVar, dghVarArr[0], Boolean.FALSE);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                c0e c0eVar = (c0e) obj2;
                zyd zydVar = (zyd) obj;
                if (zydVar.c.T()) {
                    return;
                }
                l8iVar.getLifecycle().c(this);
                FrameLayout frameLayout = (FrameLayout) c0eVar.itemView;
                WeakHashMap weakHashMap = tj20.a;
                if (frameLayout.isAttachedToWindow()) {
                    zydVar.m(c0eVar);
                    return;
                }
                return;
            case 2:
                if (j7iVar == j7i.ON_DESTROY) {
                    ((Handler) obj2).removeCallbacks((vd) obj);
                    l8iVar.getLifecycle().c(this);
                    return;
                }
                return;
            case 3:
                b4o b4oVar = (b4o) obj2;
                int i = g4o.a[j7iVar.ordinal()];
                if (i == 1) {
                    b4oVar.i(true);
                    return;
                }
                if (i == 2) {
                    b4oVar.i(false);
                    return;
                } else {
                    if (i != 3) {
                        return;
                    }
                    b4oVar.f();
                    ((m7i) obj).c(this);
                    return;
                }
            case 4:
                fhl fhlVar = (fhl) obj;
                if (j7iVar != ((j7i) obj2) || Intrinsics.f(fhlVar.b(), gxp.a)) {
                    return;
                }
                ((nqw) fhlVar.d).setValue(fhlVar.a());
                return;
            default:
                if (j7iVar == j7i.ON_PAUSE) {
                    ((e64) obj2).invoke();
                    ((sqw) obj).clear();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ pp(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public pp(zyd zydVar, c0e c0eVar) {
        this.b = (byte) 1;
        this.d = zydVar;
        this.c = c0eVar;
    }
}
