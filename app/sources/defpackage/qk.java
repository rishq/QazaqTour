package defpackage;

import io.ktor.server.application.ApplicationCallPipeline;
import io.ktor.server.application.CreatePluginUtilsKt;
import io.ktor.util.collections.ConcurrentMap;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class qk implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ qk(Function0 function0, byte b) {
        this.b = b;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                if (((f7w) obj) == f7w.Hidden) {
                    function0.invoke();
                }
                return Unit.a;
            case 1:
                function0.invoke();
                return Unit.a;
            case 2:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.s(((Number) function0.invoke()).floatValue());
                rdtVar.v(((Number) function0.invoke()).floatValue());
                return Unit.a;
            case 3:
                return ByteWriteChannelOperationsKt.invokeOnCompletion$lambda$0(function0, (Throwable) obj);
            case 4:
                function0.invoke();
                return Unit.a;
            case 5:
                function0.invoke();
                return Unit.a;
            case 6:
                return ConcurrentMap.computeIfAbsent$lambda$0(function0, obj);
            case 7:
                ((k72) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 8:
                ((i72) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 9:
                return CreatePluginUtilsKt.createRouteScopedPlugin$lambda$1(function0, (ApplicationCallPipeline) obj);
            case 10:
                return CreatePluginUtilsKt.createApplicationPlugin$lambda$0(function0, (ApplicationCallPipeline) obj);
            case 11:
                ((k72) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 12:
                ((i72) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 13:
                function0.invoke();
                return Unit.a;
            case 14:
                ((cih) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 15:
                ((cih) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 16:
                rdt rdtVar2 = (rdt) obj;
                rdtVar2.getClass();
                rdtVar2.C(-((Number) function0.invoke()).floatValue());
                return Unit.a;
            case 17:
                ((k72) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 18:
                ((i72) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 19:
                ((Boolean) obj).booleanValue();
                function0.invoke();
                return Unit.a;
            case 20:
                if (((Boolean) obj).booleanValue()) {
                    function0.invoke();
                }
                return Unit.a;
            case 21:
                if (((Boolean) obj).booleanValue()) {
                    function0.invoke();
                }
                return Unit.a;
            case 22:
                ((Boolean) obj).booleanValue();
                function0.invoke();
                return Unit.a;
            case 23:
                ((Boolean) obj).booleanValue();
                function0.invoke();
                return Unit.a;
            case 24:
                ((gj9) obj).getClass();
                return new etj(function0, (byte) 0);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((j39) obj).getClass();
                return (mug) function0.invoke();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((j39) obj).getClass();
                return (mug) function0.invoke();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((j39) obj).getClass();
                return (mug) function0.invoke();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((j39) obj).getClass();
                return (mug) function0.invoke();
            default:
                ((j39) obj).getClass();
                return (mug) function0.invoke();
        }
    }
}
