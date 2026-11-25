package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bqu implements equ {
    public final fqu b;
    public boolean c;
    public Bundle d;
    public final v2y e;

    public bqu(fqu fquVar, ol20 ol20Var) {
        fquVar.getClass();
        this.b = fquVar;
        this.e = myh.b(new de1(ol20Var, (byte) 20));
    }

    @Override // defpackage.equ
    public final Bundle a() {
        aaa.b.getClass();
        Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.d;
        if (bundle != null) {
            waj.a0(bundleX, bundle);
        }
        for (Map.Entry entry : ((cqu) this.e.getValue()).c.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((spu) entry.getValue()).b.q().a();
            if (!x9j.S(bundleA)) {
                waj.e0(bundleX, str, bundleA);
            }
        }
        this.c = false;
        return bundleX;
    }

    public final void b() {
        if (this.c) {
            return;
        }
        fqu fquVar = this.b;
        fquVar.getClass();
        Bundle bundleA = fquVar.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        aaa.b.getClass();
        Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.d;
        if (bundle != null) {
            waj.a0(bundleX, bundle);
        }
        if (bundleA != null) {
            waj.a0(bundleX, bundleA);
        }
        this.d = bundleX;
        this.c = true;
    }
}
