package defpackage;

import androidx.compose.runtime.b;
import com.qazaqtour.qazaqtour.ui.map.TrackingSaveTrailSelectionListFragment;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e3z implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ e3z(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new mgn("com.qazaqtour.debug.drawer.toolboxes.ToolboxDestination.VendorsToolboxDestination", f3z.INSTANCE, new Annotation[0]);
            case 1:
                throw new IllegalStateException("Must provide TooltipTargetHandler instance via the TooltipViewModel");
            case 2:
                return b.d(Boolean.FALSE, vlf.t);
            case 3:
                return new z9z(true);
            case 4:
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                return new oaz(aaaVar);
            case 5:
                kdw kdwVar = TrackingSaveTrailSelectionListFragment.t;
                return new w7f();
            case 6:
                return Unit.a;
            case 7:
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                return Unit.a;
            case 10:
                return Unit.a;
            case 11:
                return Unit.a;
            case 12:
                return Unit.a;
            case 13:
                return Unit.a;
            case 14:
                return b.d(Boolean.FALSE, vlf.t);
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                return new fp9(Float.NaN);
            case 18:
                return Unit.a;
            case 19:
                wtz wtzVar = TrailDetailsFragment.A2;
                return Unit.a;
            case 20:
                return Unit.a;
            case 21:
                return Unit.a;
            case 22:
                return new a52(wa00.a, (byte) 0);
            case 23:
                return new a52(myp.a, (byte) 0);
            case 24:
                return new a52(ozp.a, (byte) 0);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new a52(c0q.a, (byte) 0);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return vi00._childSerializers$_anonymous_();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return vi00._childSerializers$_anonymous_$0();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return vi00._childSerializers$_anonymous_$1();
            default:
                return vi00.c._init_$_anonymous_();
        }
    }
}
