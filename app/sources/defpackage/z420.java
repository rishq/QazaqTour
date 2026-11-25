package defpackage;

import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.model.rpc.request.UpdateProfileRequest;
import com.google.gson.Gson;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z420 extends jal {
    public final g0r A;
    public final wvh B;
    public final io6 C;
    public final hm2 s;
    public final s9 t;
    public final ba20 u;
    public final yct v;
    public final IAllTrailsService w;
    public final Gson x;
    public final v78 y;
    public final wxc z;

    public z420(hm2 hm2Var, s9 s9Var, ba20 ba20Var, yct yctVar, IAllTrailsService iAllTrailsService, Gson gson, v78 v78Var, wxc wxcVar, g0r g0rVar, wvh wvhVar, io6 io6Var) {
        this.s = hm2Var;
        this.t = s9Var;
        this.u = ba20Var;
        this.v = yctVar;
        this.w = iAllTrailsService;
        this.x = gson;
        this.y = v78Var;
        this.z = wxcVar;
        this.A = g0rVar;
        this.B = wvhVar;
        this.C = io6Var;
    }

    public static de5 a0(final z420 z420Var, final String str, final String str2, final String str3, final String str4, final boolean z, final boolean z2, final boolean z3, final String str5, final ArrayList arrayList, final g420 g420Var, final String str6, int i) {
        if ((i & 1024) != 0) {
            g420Var = null;
        }
        if ((i & 2048) != 0) {
            str6 = null;
        }
        z420Var.getClass();
        return new de5(new pe5() { // from class: x420
            @Override // defpackage.pe5
            public final void d(ee5 ee5Var) {
                String str7 = str;
                String str8 = str2;
                String str9 = str3;
                UpdateProfileRequest updateProfileRequest = new UpdateProfileRequest(str7, str8, str9, str4, String.valueOf(z), String.valueOf(z2), z3, str5, arrayList, null, g420Var, null, str6, 2048, null);
                z420 z420Var2 = z420Var;
                cn1.k0(ln1.l0(z420Var2.w.updateProfile(updateProfileRequest)), new woi(ee5Var, (byte) 3), null, new y5z(z420Var2, str9, ee5Var, (byte) 12), 2);
            }
        }, (byte) 1);
    }
}
