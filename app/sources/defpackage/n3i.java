package defpackage;

import io.ktor.server.engine.EmbeddedServer;
import io.ktor.server.engine.EmbeddedServerKt;
import io.ktor.server.netty.Netty;
import java.net.BindException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n3i extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ o3i i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3i(o3i o3iVar, int i, Continuation continuation) {
        super(2, continuation);
        this.i = o3iVar;
        this.j = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        n3i n3iVar = new n3i(this.i, this.j, continuation);
        n3iVar.h = obj;
        return n3iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((n3i) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        int i = this.j;
        to6 to6Var = (to6) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Netty netty = Netty.INSTANCE;
        o3i o3iVar = this.i;
        o3iVar.e = EmbeddedServerKt.embeddedServer$default(to6Var, netty, this.j, null, null, null, new vz(o3iVar, (byte) 16), 28, null);
        try {
            y.e("LegacyDownloadTileServer", "Starting server on port " + i);
            EmbeddedServer embeddedServer = o3iVar.e;
            if (embeddedServer == null) {
                Intrinsics.l("server");
                throw null;
            }
            embeddedServer.start(false);
            o3i.f = i;
            Runtime.getRuntime().addShutdownHook(new Thread(new z1(o3iVar, (byte) 7)));
            return Unit.a;
        } catch (BindException e) {
            try {
                EmbeddedServer embeddedServer2 = o3iVar.e;
                if (embeddedServer2 == null) {
                    Intrinsics.l("server");
                    throw null;
                }
                embeddedServer2.stop(1000L, 1000L);
                y.b("LegacyDownloadTileServer", "Error binding server to port", e);
                ln1.f0(o3iVar.c, o3iVar.d, null, new n3i(o3iVar, i + 1, null), 2);
            } catch (Throwable th) {
                y.b("LegacyDownloadTileServer", "Error starting server", th);
                Unit unit = Unit.a;
            }
        } catch (Throwable th2) {
            y.b("LegacyDownloadTileServer", "Error starting server", th2);
        }
    }
}
