package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.amplitude.core.platform.EventPlugin;
import com.amplitude.core.platform.Plugin;
import com.amplitude.core.platform.plugins.AmplitudeDestination;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qa0 extends unh implements Function1 {
    public static final qa0 A;
    public static final qa0 B;
    public static final qa0 C;
    public static final qa0 D;
    public static final qa0 E;
    public static final qa0 F;
    public static final qa0 G;
    public static final qa0 H;
    public static final qa0 I;
    public static final qa0 J;
    public static final qa0 K;
    public static final qa0 L;
    public static final qa0 i;
    public static final qa0 j;
    public static final qa0 k;
    public static final qa0 l;
    public static final qa0 m;
    public static final qa0 n;
    public static final qa0 o;
    public static final qa0 p;
    public static final qa0 q;
    public static final qa0 r;
    public static final qa0 s;
    public static final qa0 t;
    public static final qa0 u;
    public static final qa0 v;
    public static final qa0 w;
    public static final qa0 x;
    public static final qa0 y;
    public static final qa0 z;
    public final /* synthetic */ byte h;

    static {
        int i2 = 1;
        i = new qa0(i2, (byte) 0);
        j = new qa0(i2, (byte) 1);
        k = new qa0(i2, (byte) 2);
        l = new qa0(i2, (byte) 3);
        m = new qa0(i2, (byte) 4);
        n = new qa0(i2, (byte) 5);
        o = new qa0(i2, (byte) 6);
        p = new qa0(i2, (byte) 7);
        q = new qa0(i2, (byte) 8);
        r = new qa0(i2, (byte) 9);
        s = new qa0(i2, (byte) 10);
        t = new qa0(i2, (byte) 11);
        u = new qa0(i2, (byte) 12);
        v = new qa0(i2, HttpConstants.CR);
        w = new qa0(i2, (byte) 14);
        x = new qa0(i2, (byte) 15);
        y = new qa0(i2, (byte) 16);
        z = new qa0(i2, (byte) 17);
        A = new qa0(i2, (byte) 18);
        B = new qa0(i2, (byte) 19);
        C = new qa0(i2, (byte) 20);
        D = new qa0(i2, (byte) 21);
        E = new qa0(i2, (byte) 22);
        F = new qa0(i2, (byte) 23);
        G = new qa0(i2, (byte) 24);
        H = new qa0(i2, (byte) 25);
        I = new qa0(i2, (byte) 26);
        J = new qa0(i2, (byte) 27);
        K = new qa0(i2, (byte) 28);
        L = new qa0(i2, (byte) 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qa0(int i2, byte b) {
        super(i2);
        this.h = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = 1;
        switch (this.h) {
            case 0:
                Plugin plugin = (Plugin) obj;
                plugin.getClass();
                EventPlugin eventPlugin = plugin instanceof EventPlugin ? (EventPlugin) plugin : null;
                if (eventPlugin != null) {
                    AmplitudeDestination amplitudeDestination = (AmplitudeDestination) eventPlugin;
                    ln1.f0(amplitudeDestination.g().c, amplitudeDestination.g().f, null, new ra0((Object) amplitudeDestination, (Continuation) (null == true ? 1 : 0), b), 2);
                }
                return Unit.a;
            case 1:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                return Boolean.valueOf(weakReference.get() == null);
            case 2:
                return Boolean.TRUE;
            case 3:
                return Boolean.valueOf(mri.M((civ) obj));
            case 4:
                q2q q2qVar = (q2q) obj;
                bx9 bx9Var = AndroidCompositionLocals_androidKt.a;
                q2qVar.getClass();
                hzg.N(q2qVar, bx9Var);
                return ((Context) hzg.N(q2qVar, AndroidCompositionLocals_androidKt.b)).getResources();
            case 5:
                return Boolean.valueOf(mri.M((civ) obj));
            case 6:
                dgh[] dghVarArr = jiv.a;
                liv livVar = hiv.y;
                Unit unit = Unit.a;
                ((miv) obj).d(livVar, unit);
                return unit;
            case 7:
                ((Number) obj).longValue();
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                dgh[] dghVarArr2 = jiv.a;
                liv livVar2 = hiv.x;
                Unit unit2 = Unit.a;
                ((miv) obj).d(livVar2, unit2);
                return unit2;
            case 10:
                return Unit.a;
            case 11:
                return Unit.a;
            case 12:
                return new ei6(bpa.f(uq50.o0(220, 90, null, 4), 2).a(bpa.h(uq50.o0(220, 90, null, 4), 4)), bpa.g(uq50.o0(90, 0, null, 6), 2));
            case 13:
                return obj;
            case 14:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 15:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return bool2;
            case 16:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                return bool3;
            case 17:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                return bool4;
            case 18:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                return bool5;
            case 19:
                return Unit.a;
            case 20:
                return Unit.a;
            case 21:
                return Unit.a;
            case 22:
                ((Number) obj).longValue();
                return Unit.a;
            case 23:
                jk5 jk5Var = (jk5) obj;
                bvh bvhVar = jk5Var instanceof bvh ? (bvh) jk5Var : null;
                if (bvhVar != null && bvhVar.R) {
                    gmg.b("Apply is called on deactivated node " + jk5Var);
                }
                return Unit.a;
            case 24:
                return Boolean.valueOf(!(((m7l) obj) instanceof ok5));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return obj;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return uq50.b0(0.0f, 7, null);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                long j2 = ((uug) obj).a;
                return new uug(0L);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Number) obj).intValue();
                return 0;
            default:
                long j3 = ((uug) obj).a;
                return new uug(0L);
        }
    }
}
