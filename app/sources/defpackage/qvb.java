package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class qvb {
    public static final tfg a;

    static {
        kvb kvbVar = kvb.AllTrailsSort;
        bpy bpyVar = new bpy(R.string.best_match);
        mx8 mx8Var = mx8.a;
        a = isg.H(new jvb(kvbVar, bpyVar, gx8.H), new jvb(kvb.MostPopular, new bpy(R.string.most_popular), dx8.E), new jvb(kvb.Closest, new bpy(R.string.closest), gx8.v), new jvb(kvb.Seasonal, new bpy(R.string.seasonal), ax8.s), new jvb(kvb.NewlyAdded, new bpy(R.string.newly_added), hx8.m));
    }
}
