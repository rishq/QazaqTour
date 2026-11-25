package defpackage;

import com.mapbox.common.MapboxServices;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gv8 {
    public final fv8 a;

    public gv8(fv8 fv8Var) {
        fv8Var.getClass();
        this.a = fv8Var;
    }

    public final void a(long j) {
        v78 v78Var = (v78) this.a;
        muj mujVar = v78Var.p;
        mujVar.getClass();
        osx osxVar = new osx(MapboxServices.MAPS);
        osxVar.b = muj.b;
        String[] strArr = {String.valueOf(j)};
        osxVar.c = "_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        ekk ekkVarC = muj.c(mujVar.a.o(osxVar.a()));
        if (ekkVarC != null) {
            rz1 rz1Var = v78Var.v;
            long j2 = ekkVarC.l;
            if (j2 > 0) {
                rz1Var.b.e("bounds", "_id = ?", new String[]{String.valueOf(j2)});
            } else {
                rz1Var.getClass();
            }
            v78Var.k.j(ekkVarC.k);
        }
        rz1 rz1Var2 = v78Var.q;
        if (j > 0) {
            rz1Var2.b.e("lines", "map_id = ?", new String[]{String.valueOf(j)});
        } else {
            rz1Var2.getClass();
        }
        rz1 rz1Var3 = v78Var.s;
        if (j > 0) {
            rz1Var3.b.e("line_segments", "map_id = ?", new String[]{String.valueOf(j)});
        } else {
            rz1Var3.getClass();
        }
        rz1 rz1Var4 = v78Var.r;
        if (j > 0) {
            rz1Var4.b.e("line_geo_stats", "map_id = ?", new String[]{String.valueOf(j)});
        } else {
            rz1Var4.getClass();
        }
        rz1 rz1Var5 = v78Var.t;
        if (j > 0) {
            rz1Var5.b.e("polylines", "map_id = ?", new String[]{String.valueOf(j)});
        } else {
            rz1Var5.getClass();
        }
        rz1 rz1Var6 = v78Var.k;
        if (j > 0) {
            rz1Var6.b.e("locations", "map_id = ?", new String[]{String.valueOf(j)});
        } else {
            rz1Var6.getClass();
        }
        rz1 rz1Var7 = v78Var.u;
        if (j > 0) {
            rz1Var7.b.e("map_markers", "map_id = ?", new String[]{String.valueOf(j)});
        } else {
            rz1Var7.getClass();
        }
        rz1 rz1Var8 = v78Var.l;
        if (j > 0) {
            rz1Var8.b.e("map_photos", "map_id = ?", new String[]{String.valueOf(j)});
        } else {
            rz1Var8.getClass();
        }
        rz1 rz1Var9 = v78Var.y;
        rz1Var9.getClass();
        osx osxVar2 = new osx("areas");
        osxVar2.b = rz1.c;
        String[] strArr2 = {String.valueOf(j)};
        osxVar2.c = "map_id = ?";
        osxVar2.d = strArr2;
        for (c42 c42Var : rz1.b(rz1Var9.b.o(osxVar2.a()))) {
            rz1 rz1Var10 = v78Var.v;
            long j3 = c42Var.g;
            if (j3 > 0) {
                rz1Var10.b.e("bounds", "_id = ?", new String[]{String.valueOf(j3)});
            } else {
                rz1Var10.getClass();
            }
            v78Var.k.j(c42Var.f);
        }
        rz1 rz1Var11 = v78Var.y;
        if (j != 0) {
            rz1Var11.b.e("areas", "map_id = ?", new String[]{String.valueOf(j)});
        } else {
            rz1Var11.getClass();
        }
        List list = (List) khg.x0(v78Var.d.D().a, true, false, new jc8(j, (byte) 21));
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        w5k w5kVarD = v78Var.d.D();
        w5kVarD.getClass();
        list.getClass();
        khg.x0(w5kVarD.a, false, true, new nwh((Object) w5kVarD, (Object) list, (byte) 29));
    }
}
