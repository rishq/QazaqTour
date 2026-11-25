package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c860 implements thy, or50, iys {
    public static final c860 d;
    public static final c860 e;
    public static final c860 f;
    public static final c860 g;
    public static final c860 h;
    public static final c860 i;
    public static final c860 j;
    public final /* synthetic */ byte b;
    public final String c;

    static {
        byte b = 0;
        d = new c860("SHA1", b);
        e = new c860("SHA224", b);
        f = new c860("SHA256", b);
        g = new c860("SHA384", b);
        h = new c860("SHA512", b);
        byte b2 = 1;
        i = new c860("TINK", b2);
        j = new c860("NO_PREFIX", b2);
    }

    public /* synthetic */ c860(gp30 gp30Var, String str) {
        this.b = (byte) 5;
        this.c = str;
    }

    @Override // defpackage.thy
    public String G() {
        return this.c;
    }

    @Override // defpackage.or50
    public Object a(Object obj) {
        ((SQLiteDatabase) obj).delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{this.c, Integer.toString(0)});
        return null;
    }

    @Override // defpackage.thy
    public String getName() {
        return "navigator_action_list_item_start_content";
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        qt50 qt50Var = new qt50(heyVar);
        tz50 tz50Var = (tz50) ((jq60) mh1Var).getService();
        qo60 qo60Var = new qo60(qt50Var, (byte) 3);
        Parcel parcelE1 = tz50Var.E1();
        int i2 = vq40.a;
        parcelE1.writeStrongBinder(qo60Var);
        parcelE1.writeString(this.c);
        tz50Var.i1(63, parcelE1);
    }

    public String toString() {
        byte b = this.b;
        String str = this.c;
        switch (b) {
            case 0:
            case 1:
                return str;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ c860(String str, byte b) {
        this.b = b;
        this.c = str;
    }
}
