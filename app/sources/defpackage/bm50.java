package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bm50 implements nm50 {
    public final edj a;
    public final edj b;
    public final boolean c;
    public final boolean d;
    public final boolean e = false;
    public final boolean f;

    public bm50(edj edjVar, edj edjVar2, boolean z, boolean z2, boolean z3) {
        this.a = edjVar;
        this.b = edjVar2;
        this.c = z;
        this.d = z2;
        this.f = z3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028 A[DONT_INVERT] */
    @Override // defpackage.nm50
    public final void c(Object obj) {
        String str;
        long j;
        String str2;
        long j2;
        Bundle bundle = ((k050) obj).a;
        if (this.e) {
            return;
        }
        Bundle bundleA = iq50.a(bundle, "pii");
        boolean z = this.f;
        if (!z) {
            if (((Boolean) qb40.d.c.a(xa40.W2)).booleanValue()) {
                edj edjVar = this.a;
                str2 = (String) edjVar.c;
                j2 = edjVar.b;
                if (str2 != null) {
                    bundleA.putString("paidv1_id_android", str2);
                    bundleA.putLong("paidv1_creation_time_android", j2);
                }
            } else if (z) {
                if (((Boolean) qb40.d.c.a(xa40.Y2)).booleanValue()) {
                    edj edjVar2 = this.a;
                    str2 = (String) edjVar2.c;
                    j2 = edjVar2.b;
                    if (str2 != null && j2 > 0) {
                        bundleA.putString("paidv1_id_android", str2);
                        bundleA.putLong("paidv1_creation_time_android", j2);
                    }
                }
            }
        } else if (z) {
            if (((Boolean) qb40.d.c.a(xa40.Y2)).booleanValue()) {
                edj edjVar3 = this.a;
                str2 = (String) edjVar3.c;
                j2 = edjVar3.b;
                if (str2 != null) {
                    bundleA.putString("paidv1_id_android", str2);
                    bundleA.putLong("paidv1_creation_time_android", j2);
                }
            }
        }
        if (!z) {
            if (((Boolean) qb40.d.c.a(xa40.X2)).booleanValue()) {
                edj edjVar4 = this.b;
                str = (String) edjVar4.c;
                j = edjVar4.b;
                if (str != null) {
                    bundleA.putString("paidv2_id_android", str);
                    bundleA.putLong("paidv2_creation_time_android", j);
                }
                bundleA.putBoolean("paidv2_pub_option_android", this.c);
                bundleA.putBoolean("paidv2_user_option_android", this.d);
            } else if (z) {
                if (((Boolean) qb40.d.c.a(xa40.Z2)).booleanValue()) {
                    edj edjVar5 = this.b;
                    str = (String) edjVar5.c;
                    j = edjVar5.b;
                    if (str != null && j > 0) {
                        bundleA.putString("paidv2_id_android", str);
                        bundleA.putLong("paidv2_creation_time_android", j);
                    }
                    bundleA.putBoolean("paidv2_pub_option_android", this.c);
                    bundleA.putBoolean("paidv2_user_option_android", this.d);
                }
            }
        } else if (z) {
            if (((Boolean) qb40.d.c.a(xa40.Z2)).booleanValue()) {
                edj edjVar6 = this.b;
                str = (String) edjVar6.c;
                j = edjVar6.b;
                if (str != null) {
                    bundleA.putString("paidv2_id_android", str);
                    bundleA.putLong("paidv2_creation_time_android", j);
                }
                bundleA.putBoolean("paidv2_pub_option_android", this.c);
                bundleA.putBoolean("paidv2_user_option_android", this.d);
            }
        }
        if (bundleA.isEmpty()) {
            return;
        }
        bundle.putBundle("pii", bundleA);
    }

    public bm50(boolean z) {
        this.f = z;
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
    }
}
