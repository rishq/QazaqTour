package defpackage;

import com.mapbox.maps.TransitionOptions;
import com.mapbox.maps.extension.compose.style.terrain.generated.TerrainState$Holder;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class giv extends unh implements Function2 {
    public static final giv i;
    public static final giv j;
    public static final giv k;
    public static final giv l;
    public static final giv m;
    public static final giv n;
    public static final giv o;
    public static final giv p;
    public static final giv q;
    public final /* synthetic */ byte h;

    static {
        int i2 = 2;
        i = new giv(i2, (byte) 0);
        j = new giv(i2, (byte) 1);
        k = new giv(i2, (byte) 2);
        l = new giv(i2, (byte) 3);
        m = new giv(i2, (byte) 4);
        n = new giv(i2, (byte) 5);
        o = new giv(i2, (byte) 6);
        p = new giv(i2, (byte) 7);
        q = new giv(i2, (byte) 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ giv(int i2, byte b) {
        super(i2);
        this.h = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.h) {
            case 0:
                return (rwv) obj;
            case 1:
                return (String) obj;
            case 2:
                civ civVar = (civ) obj2;
                Object objValueOf = Float.valueOf(0.0f);
                whv whvVar = ((civ) obj).d;
                liv livVar = hiv.u;
                Object objG = whvVar.b.g(livVar);
                if (objG == null) {
                    objG = objValueOf;
                }
                float fFloatValue = ((Number) objG).floatValue();
                Object objG2 = civVar.d.b.g(livVar);
                if (objG2 != null) {
                    objValueOf = objG2;
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf).floatValue()));
            case 3:
                x0i x0iVar = (x0i) obj;
                y0i y0iVar = (y0i) obj2;
                x0iVar.getClass();
                y0iVar.getClass();
                s0i s0iVarH = x0iVar.a.h();
                return Integer.valueOf(((s0iVarH.m - s0iVarH.p) - y0iVar.a.p) / 2);
            case 4:
                ack ackVar = (ack) obj;
                TransitionOptions transitionOptions = (TransitionOptions) obj2;
                ackVar.getClass();
                transitionOptions.getClass();
                ln1.f0(ackVar.i, null, null, new v3k((Object) ackVar, (Object) transitionOptions, (Continuation) (objArr == true ? 1 : 0), (byte) 20), 3);
                return Unit.a;
            case 5:
                ack ackVar2 = (ack) obj;
                hex hexVar = (hex) obj2;
                ackVar2.getClass();
                hexVar.getClass();
                ln1.f0(ackVar2.i, null, null, new q93((Object) ackVar2, hexVar.b, (Object) hexVar.a, (Continuation) null, (byte) 11), 3);
                return Unit.a;
            case 6:
                khy khyVar = (khy) obj2;
                ((dju) obj).getClass();
                khyVar.getClass();
                mhy mhyVar = khyVar.a;
                Pair pair = new Pair("exaggeration", khyVar.b().a);
                if (!khyVar.b().a()) {
                    pair = null;
                }
                Pair pair2 = new Pair("exaggeration-transition", khyVar.c().a);
                if (!khyVar.c().a()) {
                    pair2 = null;
                }
                Map mapL = sjk.l(w52.v(new Pair[]{pair, pair2}));
                mhyVar.getClass();
                mapL.getClass();
                lxr lxrVar = mhyVar.a;
                return new TerrainState$Holder(lxrVar != null ? lxrVar.h() : null, mapL, mhyVar.b);
            case 7:
                Map map = (Map) obj;
                Map map2 = (Map) obj2;
                map.getClass();
                map2.getClass();
                return sjk.h(map2, map);
            default:
                ud20 ud20Var = (ud20) obj2;
                ((dju) obj).getClass();
                ud20Var.getClass();
                return ud20Var.h();
        }
    }
}
