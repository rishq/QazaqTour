package defpackage;

import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.infra.wear.datalayer.QazaqTourWearableListenerService;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new e0((m0) obj2, continuation, (byte) 0);
            case 1:
                return new e0(this.j, obj2, continuation, (byte) 1);
            case 2:
                return new e0(this.j, obj2, continuation, (byte) 2);
            case 3:
                e0 e0Var = new e0((b9) obj2, continuation, (byte) 3);
                e0Var.j = obj;
                return e0Var;
            case 4:
                return new e0(this.j, obj2, continuation, (byte) 4);
            case 5:
                return new e0(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new e0(this.j, obj2, continuation, (byte) 6);
            case 7:
                return new e0((ycd) this.j, continuation, obj2, (byte) 7);
            case 8:
                return new e0(this.j, obj2, continuation, (byte) 8);
            case 9:
                return new e0(this.j, obj2, continuation, (byte) 9);
            case 10:
                return new e0(this.j, obj2, continuation, (byte) 10);
            case 11:
                return new e0(this.j, obj2, continuation, (byte) 11);
            case 12:
                return new e0(this.j, obj2, continuation, (byte) 12);
            case 13:
                e0 e0Var2 = new e0((ks) obj2, continuation, HttpConstants.CR);
                e0Var2.j = obj;
                return e0Var2;
            case 14:
                return new e0(this.j, obj2, continuation, (byte) 14);
            case 15:
                e0 e0Var3 = new e0((ty) obj2, continuation, (byte) 15);
                e0Var3.j = obj;
                return e0Var3;
            case 16:
                return new e0((ycd) this.j, continuation, obj2, (byte) 16);
            case 17:
                return new e0((QazaqTourSettingsFragment) obj2, continuation, (byte) 17);
            case 18:
                return new e0((ycd) this.j, continuation, obj2, (byte) 18);
            case 19:
                e0 e0Var4 = new e0((j10) obj2, continuation, (byte) 19);
                e0Var4.j = obj;
                return e0Var4;
            case 20:
                e0 e0Var5 = new e0((QazaqTourWearableListenerService) obj2, continuation, (byte) 20);
                e0Var5.j = obj;
                return e0Var5;
            case 21:
                return new e0(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new e0(this.j, obj2, continuation, (byte) 22);
            case 23:
                return new e0(this.j, obj2, continuation, (byte) 23);
            case 24:
                return new e0(this.j, obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new e0(this.j, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                e0 e0Var6 = new e0((e81) obj2, continuation, (byte) 26);
                e0Var6.j = obj;
                return e0Var6;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                e0 e0Var7 = new e0((bwq) obj2, continuation, (byte) 27);
                e0Var7.j = obj;
                return e0Var7;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                e0 e0Var8 = new e0((zq1) obj2, continuation, (byte) 28);
                e0Var8.j = obj;
                return e0Var8;
            default:
                return new e0(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((e0) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((e0) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((e0) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((e0) create((sm2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((e0) create((nng) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((e0) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((e0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009a  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b8 -> B:37:0x00bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 2192
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}
