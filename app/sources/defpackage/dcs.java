package defpackage;

import android.os.Trace;
import androidx.health.platform.client.proto.q;
import androidx.health.platform.client.request.RequestContext;
import com.qazaqtour.qazaqtour.ui.navigator.overflowmenu.settings.SettingsFragment;
import com.qazaqtour.qazaqtour.ui.settings.contacts.remove.RemoveContactsFragment;
import com.mapbox.maps.LayerPosition;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dcs extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dcs(qtz qtzVar, xvh xvhVar) {
        super(0);
        this.h = (byte) 26;
        this.i = qtzVar;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00df A[LOOP:0: B:37:0x00a9->B:47:0x00df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x00e2 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return (ol20) ((ccs) obj).invoke();
            case 1:
                return (ol20) ((hhs) obj).invoke();
            case 2:
                bjs bjsVar = (bjs) obj;
                bjsVar.h = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    bjsVar.a();
                    Unit unit = Unit.a;
                    return Unit.a;
                } finally {
                    Trace.endSection();
                }
            case 3:
                return (ol20) ((yls) obj).invoke();
            case 4:
                return new dvv((k98) obj);
            case 5:
                return (RemoveContactsFragment) obj;
            case 6:
                return (ol20) ((dcs) obj).invoke();
            case 7:
                RequestContext requestContext = (RequestContext) obj;
                t7t t7tVarT = q.t();
                String str = requestContext.c;
                t7tVarT.c();
                ((q) t7tVarT.c).v(str);
                int i = requestContext.d;
                t7tVarT.c();
                ((q) t7tVarT.c).y(i);
                String str2 = requestContext.e;
                if (str2 != null) {
                    t7tVarT.c();
                    ((q) t7tVarT.c).x(str2);
                }
                boolean z = requestContext.f;
                t7tVarT.c();
                ((q) t7tVarT.c).w(z);
                return (q) t7tVarT.b();
            case 8:
                return (ol20) ((ohv) obj).invoke();
            case 9:
                return (ol20) ((ohv) obj).invoke();
            case 10:
                return (SettingsFragment) obj;
            case 11:
                return (ol20) ((dcs) obj).invoke();
            case 12:
                return ((k51) obj).invoke();
            case 13:
                return new ifx((LayerPosition) obj);
            case 14:
                return ((Function0) obj).invoke();
            case 15:
                pvh pvhVarA = ((ehx) obj).a();
                bvh bvhVar = pvhVarA.b;
                if (pvhVarA.o != ((ail) bvhVar.p()).b.d) {
                    nhl nhlVar = pvhVarA.g;
                    Object[] objArr = nhlVar.c;
                    long[] jArr = nhlVar.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if ((255 & j) < 128) {
                                        ((hvh) objArr[(i2 << 3) + i4]).d = true;
                                    }
                                    j >>= 8;
                                }
                                if (i3 == 8) {
                                    if (i2 != length) {
                                        i2++;
                                    }
                                }
                            } else if (i2 != length) {
                                i2++;
                            }
                        }
                    }
                    if (bvhVar.i != null) {
                        if (!bvhVar.H.e) {
                            bvh.V(bvhVar, false, 7);
                        }
                    } else if (!bvhVar.r()) {
                        bvh.X(bvhVar, false, 7);
                    }
                }
                return Unit.a;
            case 16:
                return (ol20) ((lqy) obj).invoke();
            case 17:
                return (ol20) ((lqy) obj).invoke();
            case 18:
                return (ol20) ((dgz) obj).invoke();
            case 19:
                return (ol20) ((dgz) obj).invoke();
            case 20:
                return (ol20) ((dgz) obj).invoke();
            case 21:
                return (ol20) ((luz) obj).invoke();
            case 22:
                return (ol20) ((luz) obj).invoke();
            case 23:
                return (ol20) ((luz) obj).invoke();
            case 24:
                return (ol20) ((luz) obj).invoke();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return (ol20) ((luz) obj).invoke();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return (hw6) ((qtz) obj).invoke();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return (ol20) ((luz) obj).invoke();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return (ol20) ((luz) obj).invoke();
            default:
                return (ol20) ((luz) obj).invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dcs(Object obj, byte b) {
        super(0);
        this.h = b;
        this.i = obj;
    }
}
