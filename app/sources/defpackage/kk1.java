package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kk1 implements equ {
    public final /* synthetic */ byte b;
    public final Object c;

    public kk1(fqu fquVar) {
        this.b = (byte) 1;
        this.c = new LinkedHashSet();
        fquVar.a.g("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.equ
    public final Bundle a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                ((mk1) obj).getDelegate().getClass();
                return bundle;
            default:
                aaa.b.getClass();
                Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                waj.g0(bundleX, "classes_to_restore", CollectionsKt.M0((LinkedHashSet) obj));
                return bundleX;
        }
    }

    public kk1(mk1 mk1Var) {
        this.b = (byte) 0;
        this.c = mk1Var;
    }
}
