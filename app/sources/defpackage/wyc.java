package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class wyc {
    public static final tfg a;

    static {
        azc azcVar = azc.All;
        bpy bpyVar = new bpy(R.string.explore_filter_header_title);
        mx8 mx8Var = mx8.a;
        ex8 ex8Var = ex8.f;
        bpy bpyVar2 = new bpy(R.string.explore_filter_header_title);
        c9g c9gVar = c9g.b;
        bzc bzcVar = new bzc(azcVar, null, bpyVar, new s8g(ex8Var, bpyVar2, c9gVar));
        azc azcVar2 = azc.Difficulty;
        bpy bpyVar3 = new bpy(R.string.difficulty);
        bpy bpyVar4 = new bpy(R.string.difficulty);
        zfx.a.getClass();
        bx8 bx8Var = bx8.u;
        s8g s8gVar = new s8g(bx8Var, new bpy(R.string.difficulty), c9gVar);
        t8g t8gVar = t8g.a;
        a = isg.H(bzcVar, new bzc(azcVar2, bpyVar3, bpyVar4, false, t8gVar, s8gVar), new bzc(azc.Length, new bpy(R.string.stats_length), new bpy(R.string.stats_length), false, t8gVar, new s8g(bx8Var, new bpy(R.string.stats_length), c9gVar)), new bzc(azc.ElevationGain, new bpy(R.string.elevation_gain_label), new bpy(R.string.elevation_gain_label), false, t8gVar, new s8g(bx8Var, new bpy(R.string.elevation_gain_label), c9gVar)), new bzc(azc.Activity, new bpy(R.string.activity), new bpy(R.string.activity), false, t8gVar, new s8g(bx8Var, new bpy(R.string.activity), c9gVar)), new bzc(azc.Features, new bpy(R.string.explore_filter_features_title), new bpy(R.string.explore_filter_features_title), false, t8gVar, new s8g(bx8Var, new bpy(R.string.explore_filter_features_title), c9gVar)));
    }

    public static tfg a() {
        return a;
    }
}
