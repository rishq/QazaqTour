package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.y;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogFragment;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogFragment;
import io.ktor.client.plugins.websocket.BuildersKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilder;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.server.netty.CIOKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kb implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ kb(ng ngVar) {
        this.b = (byte) 1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                fos.a((rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.F0(-1792723079);
                    wceVar.w(false);
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1354562439, wceVar, new mg(l7lVar, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                khg.a((rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                ta20.q((rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                k4q.p((rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                oie.f((rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                v5g.x((rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                return Character.valueOf(AsciiCharTree.Companion.build$lambda$1((CharSequence) obj, ((Integer) obj2).intValue()));
            case 8:
                o7l o7lVar = (o7l) obj;
                Function0 function0 = (Function0) obj2;
                o7lVar.getClass();
                function0.getClass();
                return b.c(o7lVar, false, null, null, function0, 15);
            case 9:
                o7l o7lVar2 = (o7l) obj;
                Function0 function1 = (Function0) obj2;
                o7lVar2.getClass();
                function1.getClass();
                return b.c(o7lVar2, false, null, null, function1, 15);
            case 10:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    oo3.h(cn3.o0(2131232801, wceVar2, 0), null, phw.e(l7lVar, 1.0f), null, ofj.i, 0.0f, null, wceVar2, 25016, SyslogConstants.LOG_AUDIT);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 11:
                return BuildersKt.webSocket$lambda$8$lambda$7((URLBuilder) obj, (URLBuilder) obj2);
            case 12:
                return BuildersKt.webSocketSession$lambda$2$lambda$1((URLBuilder) obj, (URLBuilder) obj2);
            case 13:
                return CIOKt.identityErrorHandler$lambda$0((Throwable) obj, (Continuation) obj2);
            case 14:
                return CIOKt.wrappingErrorHandler$lambda$1((Throwable) obj, (Continuation) obj2);
            case 15:
                ((Integer) obj2).getClass();
                x94.e((rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                x94.f((rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                x94.d((rk5) obj, p45.i0(1));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                x94.i((rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                x94.g((rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                x94.c((rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                cvt.m((rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                o7l o7lVar3 = (o7l) obj;
                Function0 function2 = (Function0) obj2;
                o7lVar3.getClass();
                function2.getClass();
                return b.c(o7lVar3, false, null, null, function2, 15);
            case 23:
                ((Integer) obj2).getClass();
                oy2.g((rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                return Character.valueOf(CharsKt.DefaultHttpMethods$lambda$1((HttpMethod) obj, ((Integer) obj2).intValue()));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                CollabListActionModalDialogFragment collabListActionModalDialogFragment = (CollabListActionModalDialogFragment) obj;
                y yVar = (y) obj2;
                collabListActionModalDialogFragment.getClass();
                yVar.getClass();
                collabListActionModalDialogFragment.b0(yVar, "CollabListActionModalDialogFragment");
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                CollabListActionModalDialogFragment collabListActionModalDialogFragment2 = (CollabListActionModalDialogFragment) obj;
                y yVar2 = (y) obj2;
                collabListActionModalDialogFragment2.getClass();
                yVar2.getClass();
                collabListActionModalDialogFragment2.b0(yVar2, "CollabListActionModalDialogFragment");
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                CollaboratorActionModalDialogFragment collaboratorActionModalDialogFragment = (CollaboratorActionModalDialogFragment) obj;
                y yVar3 = (y) obj2;
                collaboratorActionModalDialogFragment.getClass();
                yVar3.getClass();
                collaboratorActionModalDialogFragment.b0(yVar3, "CollaboratorActionModalDialogFragment");
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                nat.c((rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                nat.x((rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ kb(int i, byte b) {
        this.b = b;
    }

    public /* synthetic */ kb(byte b) {
        this.b = b;
    }
}
