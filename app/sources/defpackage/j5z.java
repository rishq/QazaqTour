package defpackage;

import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailAddReviewFragment;
import com.qazaqtour.qazaqtour.ui.waypoints.bottomsheet.WaypointListBottomSheetFragment;
import com.qazaqtour.feature.trip.assistant.ui.TripAssistantActivity;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j5z extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5z(g830 g830Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 16;
        xee xeeVar = xee.b;
        this.j = g830Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new j5z((q5z) obj2, continuation, (byte) 0);
            case 1:
                return new j5z((tez) obj2, continuation, (byte) 1);
            case 2:
                return new j5z((TrailAddReviewFragment) obj2, continuation, (byte) 2);
            case 3:
                j5z j5zVar = new j5z((b900) obj2, continuation, (byte) 3);
                j5zVar.i = ((Boolean) obj).booleanValue();
                return j5zVar;
            case 4:
                return new j5z((ps00) obj2, continuation, (byte) 4);
            case 5:
                return new j5z((TripAssistantActivity) obj2, continuation, (byte) 5);
            case 6:
                return new j5z((hqw) obj2, continuation, (byte) 6);
            case 7:
                return new j5z((uw00) obj2, continuation, (byte) 7);
            case 8:
                return new j5z((exx) obj2, continuation, (byte) 8);
            case 9:
                return new j5z((q810) obj2, continuation, (byte) 9);
            case 10:
                return new j5z((rkj) obj2, continuation, (byte) 10);
            case 11:
                return new j5z((sd10) obj2, continuation, (byte) 11);
            case 12:
                return new j5z((kf10) obj2, continuation, (byte) 12);
            case 13:
                return new j5z((ag10) obj2, continuation, HttpConstants.CR);
            case 14:
                return new j5z((m930) obj2, continuation, (byte) 14);
            case 15:
                return new j5z((WaypointListBottomSheetFragment) obj2, continuation, (byte) 15);
            case 16:
                xee xeeVar = xee.b;
                return new j5z((g830) obj2, continuation);
            case 17:
                return new j5z((hb30) obj2, continuation, (byte) 17);
            case 18:
                return new j5z((f2w) obj2, continuation, (byte) 18);
            default:
                return new j5z((ge30) obj2, continuation, (byte) 19);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((j5z) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((j5z) create((zs00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((j5z) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((j5z) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((j5z) create((sm2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((j5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:156:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:158:0x02d4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:157:0x02d2 -> B:159:0x02d6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j5z.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j5z(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
