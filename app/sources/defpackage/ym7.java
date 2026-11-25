package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ym7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ym7(Object obj, yq7 yq7Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.j = yq7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new ym7(this.j, obj2, continuation, (byte) 0);
            case 1:
                return new ym7(this.j, obj2, continuation, (byte) 1);
            case 2:
                return new ym7(this.j, obj2, continuation, (byte) 2);
            case 3:
                ym7 ym7Var = new ym7(this.j, obj2, continuation, (byte) 3);
                ym7Var.i = ((Boolean) obj).booleanValue();
                return ym7Var;
            case 4:
                return new ym7(this.j, obj2, continuation, (byte) 4);
            case 5:
                return new ym7(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new ym7(this.j, obj2, continuation, (byte) 6);
            case 7:
                return new ym7(this.j, obj2, continuation, (byte) 7);
            case 8:
                return new ym7(obj2, (yq7) this.j, continuation, (byte) 8);
            case 9:
                return new ym7(this.j, obj2, continuation, (byte) 9);
            case 10:
                return new ym7(obj2, (yq7) this.j, continuation, (byte) 10);
            case 11:
                return new ym7(this.j, obj2, continuation, (byte) 11);
            case 12:
                return new ym7(this.j, obj2, continuation, (byte) 12);
            case 13:
                return new ym7((Function2) this.j, (a68) obj2, continuation, HttpConstants.CR);
            case 14:
                ym7 ym7Var2 = new ym7((ca8) obj2, continuation, (byte) 14);
                ym7Var2.j = obj;
                return ym7Var2;
            case 15:
                return new ym7(this.j, obj2, continuation, (byte) 15);
            case 16:
                return new ym7(this.j, obj2, continuation, (byte) 16);
            case 17:
                ym7 ym7Var3 = new ym7((ap8) obj2, continuation, (byte) 17);
                ym7Var3.j = obj;
                return ym7Var3;
            case 18:
                return new ym7(this.j, obj2, continuation, (byte) 18);
            case 19:
                ym7 ym7Var4 = new ym7((ov9) obj2, continuation, (byte) 19);
                ym7Var4.j = obj;
                return ym7Var4;
            case 20:
                return new ym7(this.j, obj2, continuation, (byte) 20);
            case 21:
                return new ym7(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new ym7(this.j, obj2, continuation, (byte) 22);
            case 23:
                return new ym7(this.j, obj2, continuation, (byte) 23);
            case 24:
                return new ym7(this.j, obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new ym7(this.j, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new ym7(this.j, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ym7 ym7Var5 = new ym7((m2a) obj2, continuation, (byte) 27);
                ym7Var5.j = obj;
                return ym7Var5;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new ym7(this.j, obj2, continuation, (byte) 28);
            default:
                return new ym7(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((ym7) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((ym7) create((j1l) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((ym7) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ym7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:124:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:131:0x02de A[Catch: all -> 0x031f, CancellationException -> 0x0353, TryCatch #3 {CancellationException -> 0x0353, all -> 0x031f, blocks: (B:129:0x02d8, B:131:0x02de, B:133:0x0301, B:135:0x0307, B:138:0x030e, B:139:0x0317, B:145:0x0328, B:142:0x0321, B:144:0x0325), top: B:379:0x02d8 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0301 A[Catch: all -> 0x031f, CancellationException -> 0x0353, TryCatch #3 {CancellationException -> 0x0353, all -> 0x031f, blocks: (B:129:0x02d8, B:131:0x02de, B:133:0x0301, B:135:0x0307, B:138:0x030e, B:139:0x0317, B:145:0x0328, B:142:0x0321, B:144:0x0325), top: B:379:0x02d8 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0321 A[Catch: all -> 0x031f, CancellationException -> 0x0353, TryCatch #3 {CancellationException -> 0x0353, all -> 0x031f, blocks: (B:129:0x02d8, B:131:0x02de, B:133:0x0301, B:135:0x0307, B:138:0x030e, B:139:0x0317, B:145:0x0328, B:142:0x0321, B:144:0x0325), top: B:379:0x02d8 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0325 A[Catch: all -> 0x031f, CancellationException -> 0x0353, TryCatch #3 {CancellationException -> 0x0353, all -> 0x031f, blocks: (B:129:0x02d8, B:131:0x02de, B:133:0x0301, B:135:0x0307, B:138:0x030e, B:139:0x0317, B:145:0x0328, B:142:0x0321, B:144:0x0325), top: B:379:0x02d8 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0339  */
    /* JADX WARN: Code duplicated, block: B:379:0x02d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x02c7 -> B:117:0x02a0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x016e -> B:62:0x0172). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 2090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym7.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ym7(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ym7(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}
