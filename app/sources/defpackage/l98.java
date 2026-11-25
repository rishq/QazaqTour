package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class l98 {
    public static final /* synthetic */ dgh[] a = {new lkr(l98.class, "dataStoreUser", "getDataStoreUser(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1), new lkr(l98.class, "legacyUpsellDrawerDatastore", "getLegacyUpsellDrawerDatastore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1)};
    public static final ea8 b;
    public static final izq c;

    static {
        ft10 ft10Var = ft10.a;
        ij ijVar = new ij((byte) 23);
        pi9 pi9Var = pi9.a;
        b = new ea8(new us5((byte) 22), ijVar, al6.J(yn8.b.plus(ln1.f())));
        c = ut3.K0("upsell_drawer_cooldown_data", null, 14);
    }

    public static final k98 a(Context context) {
        return (k98) b.getValue(context, a[0]);
    }
}
