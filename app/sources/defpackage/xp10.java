package defpackage;

import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import com.google.android.material.textfield.TextInputEditText;
import io.ktor.http.Url;
import io.ktor.websocket.WebSocketExtensionFactory;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xp10 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xp10(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Url.encodedPath_delegate$lambda$3((List) obj2, (Url) obj);
            case 1:
                int i = UserContentListActivity.Q;
                return pw5.q(ContentListFragment.i1, (qzi) obj2, (String) obj, 4);
            case 2:
                jx10 jx10Var = (jx10) obj2;
                kx10 kx10Var = (kx10) obj;
                long j = kx10Var.a;
                sdi sdiVar = kx10Var.n.b;
                if (sdiVar != null) {
                    jx10Var.u.v(j, sdiVar, new tb2(jx10Var, j, sdiVar, (byte) 3));
                } else {
                    y.c("UserDetailsViewModel", "no action LinkModel when one is expected", true);
                    cl20 cl20Var = jx10Var.H;
                    jx10Var.d.getClass();
                    cl20Var.b(jv10.f);
                }
                return Unit.a;
            case 3:
                ((Function1) obj2).invoke((j120) obj);
                return Boolean.TRUE;
            case 4:
                h620 h620Var = (h620) obj2;
                return new l8a((aih) h620Var.a.getValue(), h620Var.b, (ufy) obj, h620Var.c);
            case 5:
                ((TextInputEditText) obj2).removeTextChangedListener((xo4) obj);
                return Unit.a;
            case 6:
                return new muu(((er20) obj).c.d, (ViewGroup) obj2);
            case 7:
                ur20 ur20Var = (ur20) obj;
                ((nr20) obj2).m(ur20Var.b.a, ur20Var.a);
                return Unit.a;
            case 8:
                gt20 gt20Var = (gt20) obj2;
                long j2 = ((us20) obj).a.a;
                vs20 vs20Var = (vs20) gt20Var.U4().b.get(Long.valueOf(j2));
                boolean z = true;
                Continuation continuation = null;
                su20 su20Var = vs20Var != null ? vs20Var.d : null;
                dl20 dl20Var = gt20Var.d;
                byte b2 = 0;
                if ((su20Var != null ? su20Var.f : null) == b610.DisplayOriginalText) {
                    z = false;
                }
                Locale locale = Locale.getDefault();
                locale.getClass();
                String language = locale.getLanguage();
                language.getClass();
                dt20 dt20Var = new dt20(language, z);
                qxa qxaVar = dl20Var.c;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(dt20Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) dt20Var, continuation, (byte) 29), 3);
                if ((su20Var != null ? su20Var.b : null) == null) {
                    ln1.f0(a930.G(gt20Var), null, null, new z32(j2, gt20Var, continuation, HttpConstants.CR), 3);
                } else {
                    gt20Var.c.I4(new ft20(gt20Var, j2, b2));
                }
                return Unit.a;
            case 9:
                ((Function1) obj2).invoke(new d50(((gu20) obj).a));
                return Unit.a;
            case 10:
                ou20 ou20Var = (ou20) obj;
                ((hu20) obj2).H2(ou20Var.c, ou20Var.a);
                return Unit.a;
            case 11:
                return ((WebSocketExtensionFactory) obj2).install((Function1) obj);
            case 12:
                egj.a0((uwl) obj2, (xc30) obj, zc30.INSTANCE);
                return Unit.a;
            default:
                egj.a0((uwl) obj2, (zc30) obj, new xc30(null));
                return Unit.a;
        }
    }
}
