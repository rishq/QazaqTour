package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import defpackage.k530;
import defpackage.ljs;
import defpackage.uk4;
import defpackage.vk4;
import defpackage.xm;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public ljs a;
    public ArrayList b;
    public byte c;
    public byte d;
    public short e;
    public short f;

    public static void b(h hVar) {
        int i = hVar.mFlags;
        if (!hVar.isInvalid() && (i & 4) == 0) {
            hVar.getOldPosition();
            hVar.getAbsoluteAdapterPosition();
        }
    }

    public abstract boolean a(h hVar, h hVar2, xm xmVar, xm xmVar2);

    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x0074, please report this as an issue */
    public final void c(h hVar) {
        ljs ljsVar = this.a;
        if (ljsVar != null) {
            RecyclerView recyclerView = ljsVar.a;
            boolean z = true;
            hVar.setIsRecyclable(true);
            if (hVar.mShadowedHolder != null && hVar.mShadowingHolder == null) {
                hVar.mShadowedHolder = null;
            }
            hVar.mShadowingHolder = null;
            if (hVar.shouldBeKeptAsChild()) {
                return;
            }
            View view = hVar.itemView;
            f fVar = recyclerView.d;
            recyclerView.q0();
            vk4 vk4Var = recyclerView.g;
            uk4 uk4Var = vk4Var.b;
            ljs ljsVar2 = vk4Var.a;
            byte b = vk4Var.d;
            if (b != 1) {
                if (b == 2) {
                    k530.f("Cannot call removeViewIfHidden within removeViewIfHidden");
                    return;
                }
                try {
                    vk4Var.d = (byte) 2;
                    int iIndexOfChild = ljsVar2.a.indexOfChild(view);
                    if (iIndexOfChild == -1) {
                        vk4Var.k(view);
                    } else if (uk4Var.d(iIndexOfChild)) {
                        uk4Var.f(iIndexOfChild);
                        vk4Var.k(view);
                        ljsVar2.c(iIndexOfChild);
                    } else {
                        vk4Var.d = (byte) 0;
                    }
                    vk4Var.d = (byte) 0;
                    if (z) {
                        h hVarN = RecyclerView.N(view);
                        fVar.l(hVarN);
                        fVar.i(hVarN);
                        if (RecyclerView.Z1) {
                            Log.d("RecyclerView", "after removing animated view: " + view + ", " + recyclerView);
                        }
                    }
                    recyclerView.r0(!z);
                    if (z && hVar.isTmpDetached()) {
                        recyclerView.removeDetachedView(hVar.itemView, false);
                        return;
                    }
                } catch (Throwable th) {
                    vk4Var.d = (byte) 0;
                    throw th;
                }
            }
            if (vk4Var.e != view) {
                k530.f("Cannot call removeViewIfHidden within removeView(At) for a different view");
                return;
            }
            z = false;
            if (z) {
                h hVarN2 = RecyclerView.N(view);
                fVar.l(hVarN2);
                fVar.i(hVarN2);
                if (RecyclerView.Z1) {
                    Log.d("RecyclerView", "after removing animated view: " + view + ", " + recyclerView);
                }
            }
            recyclerView.r0(!z);
            if (z) {
            }
        }
    }

    public abstract void d(h hVar);

    public abstract void e();

    public abstract boolean f();
}
