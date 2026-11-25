package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dn50 implements om50 {
    public final JSONObject a;

    public dn50(Context context) {
        this.a = f2w.J(context, VersionInfoParcel.Z());
    }

    @Override // defpackage.om50
    public final int b() {
        return 46;
    }

    @Override // defpackage.om50
    public final lpi g() {
        return ((Boolean) qb40.d.c.a(xa40.Cb)).booleanValue() ? ha50.e(new cn50()) : ha50.e(new ql50(this, (byte) 3));
    }
}
