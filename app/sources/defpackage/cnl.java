package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cnl implements Comparable {
    public final enl b;
    public final Bundle c;
    public final boolean d;
    public final int e;
    public final boolean f;
    public final int g;

    public cnl(enl enlVar, Bundle bundle, boolean z, int i, boolean z2, int i2) {
        this.b = enlVar;
        this.c = bundle;
        this.d = z;
        this.e = i;
        this.f = z2;
        this.g = i2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(cnl cnlVar) {
        cnlVar.getClass();
        boolean z = cnlVar.d;
        boolean z2 = this.d;
        if (z2 && !z) {
            return 1;
        }
        if (!z2 && z) {
            return -1;
        }
        int i = cnlVar.e;
        boolean z3 = cnlVar.f;
        Bundle bundle = cnlVar.c;
        int i2 = this.e - i;
        if (i2 > 0) {
            return 1;
        }
        if (i2 < 0) {
            return -1;
        }
        Bundle bundle2 = this.c;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int iC0 = x9j.c0(bundle2);
            bundle.getClass();
            int iC1 = iC0 - x9j.c0(bundle);
            if (iC1 > 0) {
                return 1;
            }
            if (iC1 < 0) {
                return -1;
            }
        }
        boolean z4 = this.f;
        if (z4 && !z3) {
            return 1;
        }
        if (z4 || !z3) {
            return this.g - cnlVar.g;
        }
        return -1;
    }
}
