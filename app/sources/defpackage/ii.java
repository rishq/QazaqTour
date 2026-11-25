package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ii {
    public static final Map a;
    public static final Map b;
    public static final nj c;

    static {
        cn cnVar = cn.Hiking;
        Pair pair = new Pair(cnVar, new nj(5.7d, 5.7d));
        cn cnVar2 = cn.Walking;
        Pair pair2 = new Pair(cnVar2, new nj(5.7d, 5.7d));
        cn cnVar3 = cn.Backpacking;
        Pair pair3 = new Pair(cnVar3, new nj(5.7d, 5.7d));
        cn cnVar4 = cn.MountainBiking;
        Pair pair4 = new Pair(cnVar4, new nj(15.6d, 15.6d));
        Pair pair5 = new Pair(cn.OffRoadBiking, new nj(15.6d, 15.6d));
        cn cnVar5 = cn.TrailRunning;
        Pair pair6 = new Pair(cnVar5, new nj(11.4d, 11.4d));
        cn cnVar6 = cn.RoadBiking;
        Pair pair7 = new Pair(cnVar6, new nj(20.1d, 20.1d));
        cn cnVar7 = cn.BikeTouring;
        a = sjk.e(pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair(cnVar7, new nj(20.1d, 20.1d)), new Pair(cn.PaddleSports, new nj(5.7d, 5.7d)), new Pair(cn.Skiing, new nj(15.6d, 15.6d)), new Pair(cn.SnowShoeing, new nj(5.7d, 5.7d)), new Pair(cn.CrossCountrySkiing, new nj(5.7d, 5.7d)));
        Double dValueOf = Double.valueOf(5.6d);
        Pair pair8 = new Pair(cnVar, dValueOf);
        Pair pair9 = new Pair(cnVar2, dValueOf);
        Pair pair10 = new Pair(cnVar3, dValueOf);
        Pair pair11 = new Pair(cnVar4, Double.valueOf(12.2d));
        Pair pair12 = new Pair(cnVar5, Double.valueOf(8.6d));
        Double dValueOf2 = Double.valueOf(15.9d);
        b = sjk.e(pair8, pair9, pair10, pair11, pair12, new Pair(cnVar6, dValueOf2), new Pair(cnVar7, dValueOf2));
        c = new nj(5.7d, 5.7d);
    }

    public static final nj a(cn cnVar) {
        cnVar.getClass();
        Object obj = a.get(cnVar);
        if (obj == null) {
            obj = c;
        }
        return (nj) obj;
    }
}
