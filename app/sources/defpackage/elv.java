package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.a;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class elv implements tl6, px5, sg5, kny, jhr, bal, nup, saa, kax, tr3, g {
    public static final elv b = new elv();
    public static final String[] c = {"failed to connect to invalid.local.invali", "SSL handshake timed out", "Unable to resolve host \"invalid.local.invali\"", "Trust anchor for certification path not found", "Connection closed by peer"};
    public static final elv d = new elv();
    public static final elv e = new elv();
    public static final elv f = new elv();
    public static final elv g = new elv();
    public static final elv h = new elv();
    public static final elv i = new elv();
    public static final elv j = new elv();
    public static final elv k = new elv();
    public static final elv l = new elv();
    public static final elv m = new elv();
    public static final elv n = new elv();
    public static final elv o = new elv();
    public static final elv p = new elv();
    public static final elv q = new elv();
    public static final elv r = new elv();
    public static final elv s = new elv();
    public static final elv t = new elv();
    public static final elv u = new elv();
    public static final elv v = new elv();
    public static final /* synthetic */ elv w = new elv();

    /* JADX WARN: Code duplicated, block: B:30:0x005a A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #1 {all -> 0x00c1, blocks: (B:5:0x000f, B:7:0x0013, B:19:0x0037, B:21:0x0040, B:30:0x005a, B:39:0x0073, B:48:0x008b, B:62:0x00ba, B:47:0x0088, B:38:0x0070, B:29:0x0057, B:17:0x0031, B:11:0x001f, B:14:0x0029, B:24:0x004c, B:42:0x007f, B:51:0x0097, B:54:0x00a1, B:56:0x00a7, B:59:0x00ae, B:33:0x0066), top: B:74:0x000f, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0073 A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #1 {all -> 0x00c1, blocks: (B:5:0x000f, B:7:0x0013, B:19:0x0037, B:21:0x0040, B:30:0x005a, B:39:0x0073, B:48:0x008b, B:62:0x00ba, B:47:0x0088, B:38:0x0070, B:29:0x0057, B:17:0x0031, B:11:0x001f, B:14:0x0029, B:24:0x004c, B:42:0x007f, B:51:0x0097, B:54:0x00a1, B:56:0x00a7, B:59:0x00ae, B:33:0x0066), top: B:74:0x000f, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x008b A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #1 {all -> 0x00c1, blocks: (B:5:0x000f, B:7:0x0013, B:19:0x0037, B:21:0x0040, B:30:0x005a, B:39:0x0073, B:48:0x008b, B:62:0x00ba, B:47:0x0088, B:38:0x0070, B:29:0x0057, B:17:0x0031, B:11:0x001f, B:14:0x0029, B:24:0x004c, B:42:0x007f, B:51:0x0097, B:54:0x00a1, B:56:0x00a7, B:59:0x00ae, B:33:0x0066), top: B:74:0x000f, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1 A[Catch: all -> 0x00b9, TryCatch #4 {all -> 0x00b9, blocks: (B:51:0x0097, B:54:0x00a1, B:56:0x00a7, B:59:0x00ae), top: B:79:0x0097, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7 A[Catch: all -> 0x00b9, TryCatch #4 {all -> 0x00b9, blocks: (B:51:0x0097, B:54:0x00a1, B:56:0x00a7, B:59:0x00ae), top: B:79:0x0097, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final boolean P(View view) {
        boolean z;
        TextView textView;
        TextView textView2;
        TextView textView3;
        String strJ;
        boolean zMatches;
        elv elvVar = b;
        Set set = qp6.a;
        if (set.contains(elv.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            TextView textView4 = (TextView) view;
            if (set.contains(elvVar)) {
                z = false;
            } else {
                try {
                    z = textView4.getInputType() == 128 ? true : textView4.getTransformationMethod() instanceof PasswordTransformationMethod;
                } catch (Throwable th) {
                    qp6.a(elvVar, th);
                    z = false;
                }
            }
            if (!z && !elvVar.O((TextView) view)) {
                TextView textView5 = (TextView) view;
                if (qp6.a.contains(elvVar)) {
                    textView = (TextView) view;
                    if (qp6.a.contains(elvVar)) {
                        textView2 = (TextView) view;
                        if (qp6.a.contains(elvVar)) {
                            textView3 = (TextView) view;
                            if (qp6.a.contains(elvVar)) {
                                zMatches = false;
                            } else {
                                try {
                                    if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = nk20.j(textView3);
                                        if (strJ != null || strJ.length() == 0) {
                                            zMatches = false;
                                        } else {
                                            zMatches = Patterns.EMAIL_ADDRESS.matcher(strJ).matches();
                                        }
                                    }
                                } catch (Throwable th2) {
                                    qp6.a(elvVar, th2);
                                }
                            }
                            if (!zMatches) {
                                return false;
                            }
                        } else {
                            try {
                                if (textView2.getInputType() != 3) {
                                    textView3 = (TextView) view;
                                    if (qp6.a.contains(elvVar)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = nk20.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                }
                            } catch (Throwable th3) {
                                qp6.a(elvVar, th3);
                            }
                        }
                    } else {
                        try {
                            if (textView.getInputType() != 112) {
                                textView2 = (TextView) view;
                                if (qp6.a.contains(elvVar)) {
                                    textView3 = (TextView) view;
                                    if (qp6.a.contains(elvVar)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = nk20.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                } else if (textView2.getInputType() != 3) {
                                    textView3 = (TextView) view;
                                    if (qp6.a.contains(elvVar)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = nk20.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            qp6.a(elvVar, th4);
                        }
                    }
                } else {
                    try {
                        if (textView5.getInputType() != 96) {
                            textView = (TextView) view;
                            if (qp6.a.contains(elvVar)) {
                                textView2 = (TextView) view;
                                if (qp6.a.contains(elvVar)) {
                                    textView3 = (TextView) view;
                                    if (qp6.a.contains(elvVar)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = nk20.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                } else if (textView2.getInputType() != 3) {
                                    textView3 = (TextView) view;
                                    if (qp6.a.contains(elvVar)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = nk20.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                }
                            } else if (textView.getInputType() != 112) {
                                textView2 = (TextView) view;
                                if (qp6.a.contains(elvVar)) {
                                    textView3 = (TextView) view;
                                    if (qp6.a.contains(elvVar)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = nk20.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                } else if (textView2.getInputType() != 3) {
                                    textView3 = (TextView) view;
                                    if (qp6.a.contains(elvVar)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = nk20.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        qp6.a(elvVar, th5);
                    }
                }
            }
            return true;
        } catch (Throwable th6) {
            qp6.a(elv.class, th6);
            return false;
        }
    }

    public static void S() {
        throw new IllegalStateException("SDK not initialized");
    }

    public static Object T(List list) {
        list.getClass();
        try {
            ect ectVar = gct.c;
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new rdp(((xqa) it.next()).c, qdp.c, ""));
            }
            return new qip(arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    public void A(k6y k6yVar, o6y o6yVar, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        o6yVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1207359257);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(k6yVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.f(o6yVar.ordinal()) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i5 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                byte b2 = 25;
                c5q.g(e78.w(o7lVar4), new j42(8.0f, true, new b31(b2)), new j42(8.0f, true, new b31(b2)), null, 0, 0, szr.K(427743998, wceVar, new x9w(k6yVar, o6yVar, (byte) 8)), wceVar, 1573296, 56);
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new oq4((Object) this, (Object) k6yVar, (Object) o6yVar, o7lVar3, i2, i3, (byte) 14);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            if (i5 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            byte b3 = 25;
            c5q.g(e78.w(o7lVar4), new j42(8.0f, true, new b31(b3)), new j42(8.0f, true, new b31(b3)), null, 0, 0, szr.K(427743998, wceVar, new x9w(k6yVar, o6yVar, (byte) 8)), wceVar, 1573296, 56);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4((Object) this, (Object) k6yVar, (Object) o6yVar, o7lVar3, i2, i3, (byte) 14);
        }
    }

    public void B(Drawable drawable, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(257732500);
        int i3 = (wceVar.j(drawable) ? 4 : 2) | i2;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVarN = phw.n(l7l.b, kj6.e);
            boolean zJ = wceVar.j(drawable);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new lqw((Object) drawable, (byte) 10);
                wceVar.R0(objO0);
            }
            rj3.a(yg8.x(o7lVarN, (Function1) objO0), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(this, drawable, i2, b2);
        }
    }

    public void C(final Icon icon, rk5 rk5Var, final int i2) {
        f6s f6sVarE;
        Function2 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2116504409);
        int i3 = (wceVar.j(icon) ? 4 : 2) | i2;
        final byte b2 = 0;
        final byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            boolean zH = wceVar.h(icon) | wceVar.h(context);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = icon.loadDrawable(context);
                wceVar.R0(objO0);
            }
            Drawable drawable = (Drawable) objO0;
            if (drawable == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2(this, icon, i2, b2) { // from class: jjy
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ elv c;
                        public final /* synthetic */ Icon d;

                        {
                            this.b = b2;
                            this.c = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b4 = this.b;
                            Icon icon2 = this.d;
                            elv elvVar = this.c;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case 0:
                                    elvVar.C(icon2, rk5Var2, p45.i0(49));
                                    break;
                                default:
                                    elvVar.C(icon2, rk5Var2, p45.i0(49));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            } else {
                B(drawable, wceVar, 48);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2(this, icon, i2, b3) { // from class: jjy
                public final /* synthetic */ byte b;
                public final /* synthetic */ elv c;
                public final /* synthetic */ Icon d;

                {
                    this.b = b3;
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = this.b;
                    Icon icon2 = this.d;
                    elv elvVar = this.c;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            elvVar.C(icon2, rk5Var2, p45.i0(49));
                            break;
                        default:
                            elvVar.C(icon2, rk5Var2, p45.i0(49));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public void D(x8g x8gVar, String str, o7l o7lVar, n8g n8gVar, ufx ufxVar, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        ufx ufxVar2;
        int i5;
        o7l o7lVar3;
        ufx ufxVar3;
        n8g n8gVar2;
        x8gVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(383927226);
        int i6 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i6 |= wceVar.h(str) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 = i6 | 384;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i6 | (wceVar.h(o7lVar2) ? 256 : 128);
        }
        int i8 = i3 & 8;
        if (i8 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= wceVar.f(n8gVar == null ? -1 : n8gVar.ordinal()) ? 2048 : 1024;
        }
        int i9 = i3 & 16;
        if (i9 != 0) {
            i5 = i4 | 24576;
            ufxVar2 = ufxVar;
        } else {
            ufxVar2 = ufxVar;
            i5 = i4 | (wceVar.h(ufxVar2) ? 16384 : 8192);
        }
        if (wceVar.t0(i5 & 1, (i5 & 9363) != 9362)) {
            o7l o7lVar4 = i7 != 0 ? l7l.b : o7lVar2;
            n8g n8gVar3 = i8 != 0 ? n8g.Medium : n8gVar;
            ufx ufxVar4 = i9 != 0 ? null : ufxVar2;
            int i10 = (i5 & 14) | 48;
            int i11 = i5 << 3;
            ofj.p.a(x8gVar, c9g.b, str, o7lVar4, n8gVar3, ufxVar4, wceVar, i10 | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (i11 & 458752), 0);
            o7lVar3 = o7lVar4;
            n8gVar2 = n8gVar3;
            ufxVar3 = ufxVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            ufxVar3 = ufxVar2;
            n8gVar2 = n8gVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tag(this, x8gVar, str, o7lVar3, n8gVar2, ufxVar3, i2, i3, (byte) 0);
        }
    }

    public void E(Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1547040066);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ss4.i.k(new bpy(R.string.park_download_dialog_out_of_storage_title), new tb60(new bpy(R.string.park_download_dialog_out_of_storage_confirm_button), function0), null, new bpy(R.string.park_download_dialog_out_of_storage_description), null, function1, null, null, wceVar, 100663296 | ((i3 << 12) & 458752), 212);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o(this, function0, function1, i2, HttpConstants.CR);
        }
    }

    public void F(final Function0 function0, final Function0 function1, final Function0 function2, final double d2, rk5 rk5Var, final int i2) {
        Function0 function3;
        wce wceVar;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1558002386);
        int i3 = (wceVar2.j(function0) ? 4 : 2) | i2 | (wceVar2.j(function1) ? 32 : 16);
        if ((i2 & 384) == 0) {
            function3 = function2;
            i3 |= wceVar2.j(function3) ? 256 : 128;
        } else {
            function3 = function2;
        }
        int i4 = i3 | (wceVar2.d(d2) ? 2048 : 1024);
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            boolean z = (i4 & 7168) == 2048;
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = String.valueOf(gmk.a(d2));
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            ss4.i.a(new bpy(R.string.park_download_dialog_remove_downloaded_park_title), new tb60(new bpy(R.string.park_download_dialog_remove_downloaded_park_cancel_button), function0), new tb60(new bpy(R.string.park_download_dialog_remove_downloaded_park_confirm_button), function1), null, null, dpy.e(R.string.park_download_dialog_remove_downloaded_park_description, dpy.f((String) objO0)), null, function3, null, null, wceVar, (i4 << 15) & 29360128, 0, 856);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: dap
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.F(function0, function1, function2, d2, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public void G(Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1120295204);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ss4.i.a(new bpy(R.string.park_download_dialog_retry_download_title), new tb60(new bpy(R.string.park_download_dialog_retry_download_confirm_button), function0), new tb60(new bpy(R.string.park_download_dialog_retry_download_cancel_button), function1), null, null, new bpy(R.string.park_download_dialog_retry_download_description), null, function2, null, null, wceVar, (i3 << 15) & 29360128, 6, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) this, function0, (Object) function1, (Object) function2, i2, (byte) 3);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void H(final boolean z, final boolean z2, final Function0 function0, final mbv mbvVar, final o7l o7lVar, final boolean z3, rk5 rk5Var, final int i2) {
        int i3;
        boolean z4;
        boolean z5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(390004357);
        int i4 = i2 & 6;
        kdu kduVar = kdu.a;
        if (i4 == 0) {
            i3 = (wceVar.h(kduVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            z4 = z;
            i3 |= wceVar.i(z4) ? 32 : 16;
        } else {
            z4 = z;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.i(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? wceVar.h(mbvVar) : wceVar.j(mbvVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= wceVar.i(z3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO0;
            w5x w5xVarB = ub1.b((!((Boolean) e78.o(lglVar, wceVar).getValue()).booleanValue() || z2) ? 0.0f : 1.0f, null, null, wceVar, 0, 30);
            mx8 mx8Var = zfx.a;
            long jC = vz4.c(wy8.d.d(wceVar), ((Number) w5xVarB.getValue()).floatValue());
            boolean z6 = (i3 & 896) == 256;
            Object objO1 = wceVar.o0();
            byte b2 = 14;
            if (z6 || objO1 == pk5Var) {
                objO1 = new vj2(z2, b2);
                wceVar.R0(objO1);
            }
            o7l o7lVarA = l7l.b;
            o7l o7lVarC = yhv.c(o7lVarA, true, (Function1) objO1);
            boolean z7 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO2 = wceVar.o0();
            if (z7 || objO2 == pk5Var) {
                objO2 = b.d(Boolean.valueOf(z4), vlf.t);
                wceVar.R0(objO2);
            }
            uhl uhlVar = (uhl) objO2;
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                o7lVarA = kduVar.a(1.0f, o7lVarA, true);
            }
            o7l o7lVarD = o7lVarA.d(o7lVarC);
            owt owtVar = qdv.a;
            o7l o7lVarN = yg8.n(hzg.i(phw.c(phw.i(o7lVarD, 40.0f, 0.0f, 2), 1.0f), qdv.a), jC, bb20.k);
            boolean z8 = (i3 & 7168) == 2048;
            Object objO3 = wceVar.o0();
            if (z8 || objO3 == pk5Var) {
                objO3 = new zyp(function0, (byte) 28);
                wceVar.R0(objO3);
            }
            boolean z9 = mbvVar instanceof mbv;
            o7l o7lVarB = u2j.B(ut3.H0(androidx.compose.foundation.b.b(o7lVarN, lglVar, null, true, null, null, (Function0) objO3, 24), 10.0f, 0.0f, 2).d(o7lVar), new odv(z9 ? mbvVar.a.toString() : "Unknown Segment"), wceVar, 0);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (z9) {
                wceVar.F0(1273302528);
                cpy cpyVar = mbvVar.a;
                boolean zH = wceVar.h(uhlVar);
                Object objO4 = wceVar.o0();
                if (zH || objO4 == pk5Var) {
                    objO4 = new kmt(uhlVar, (byte) 14);
                    wceVar.R0(objO4);
                }
                z5 = true;
                q.I(cpyVar, z2, (Function0) objO4, z3, wceVar, ((i3 >> 6) & 57344) | ((i3 >> 3) & SyslogConstants.LOG_ALERT) | 1572864);
                wceVar.w(false);
            } else {
                z5 = true;
                wceVar.F0(-1067286609);
                wceVar.w(false);
            }
            wceVar.w(z5);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ldv
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.H(z, z2, function0, mbvVar, o7lVar, z3, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public void I(cpy cpyVar, boolean z, Function0 function0, boolean z2, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        ufx ufxVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1536105517);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(cpyVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(null) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.i(z2) ? 16384 : 8192;
        }
        int i4 = i3 | 196608;
        if (wceVar2.t0(i4 & 1, (74899 & i4) != 74898)) {
            if (!z) {
                mx8 mx8Var = zfx.a;
                ufxVar = o29.d;
            } else if (z2) {
                mx8 mx8Var2 = zfx.a;
                ufxVar = m29.d;
            } else {
                mx8 mx8Var3 = zfx.a;
                ufxVar = l29.d;
            }
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, l7l.b);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            wceVar2.F0(285285388);
            wceVar2.w(false);
            ufx ufxVar2 = ufxVar;
            vlf vlfVar = vlf.u;
            boolean z3 = false;
            viy viyVar = viy.Size100;
            uhy uhyVar = new uhy(3);
            if ((i4 & 896) == 256) {
                z3 = true;
            }
            Object objO0 = wceVar2.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new zik(function0, (byte) 16);
                wceVar2.R0(objO0);
            }
            vlfVar.J(cpyVar, null, uhyVar, ufxVar2, viyVar, 0, 1, (Function1) objO0, null, null, wceVar2, (i4 & 14) | 1597440, 802);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja4(this, cpyVar, z, function0, z2, i2);
        }
    }

    public void J(p6y p6yVar, o6y o6yVar, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        wce wceVar;
        o7l o7lVar3;
        p6yVar.getClass();
        o6yVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1188480083);
        int i5 = (wceVar2.h(p6yVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i5 |= wceVar2.f(o6yVar.ordinal()) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i5 | (wceVar2.h(o7lVar2) ? 256 : 128);
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.h(this) ? 2048 : 1024;
        }
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            o7l o7lVar4 = i6 != 0 ? l7l.b : o7lVar2;
            vlf vlfVar = vlf.u;
            mx8 mx8Var = zfx.a;
            o7l o7lVarW = e78.w(ut3.G0(uq50.m(o7lVar4, 1.0f, hz8.d.d(wceVar2), pwt.b(4.0f)), o6yVar.m577getHorizontalPaddingD9Ej5fM(), o6yVar.m578getVerticalPaddingD9Ej5fM()));
            String str = p6yVar.a;
            wceVar = wceVar2;
            vlfVar.I(yjx.g(str, str), o7lVarW, null, o29.d, o6yVar.getTextStyle(), 0, 0, null, null, null, wceVar, 0, 0, 996);
            o7lVar3 = o7lVar4;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gq5((byte) 8, i2, i3, (Object) this, (Object) p6yVar, (Object) o6yVar, (Object) o7lVar3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0143 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:101:0x0145  */
    /* JADX WARN: Code duplicated, block: B:103:0x019f  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:88:0x0106  */
    /* JADX WARN: Code duplicated, block: B:89:0x0108  */
    /* JADX WARN: Code duplicated, block: B:92:0x0111 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x0136  */
    /* JADX WARN: Multi-variable type inference failed */
    public void K(float f2, final pr4 pr4Var, final int i2, final Function1 function1, o7l o7lVar, Function1 function2, rk5 rk5Var, final int i3, final int i4) {
        float f3;
        int i5;
        pr4 pr4Var2;
        int i6;
        o7l o7lVar2;
        int i7;
        Function1 function3;
        int i8;
        boolean z;
        wce wceVar;
        final o7l o7lVar3;
        final Function1 function4;
        f6s f6sVarE;
        o7l o7lVar4;
        pk5 pk5Var;
        Function1 function5;
        Object[] objArr;
        Object objO0;
        fqw fqwVar;
        boolean z2;
        boolean z3;
        Object objO1;
        boolean z4;
        Object objO2;
        Object objO3;
        pr4Var.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(326266442);
        if ((i3 & 6) == 0) {
            f3 = f2;
            i5 = (wceVar2.e(f3) ? 4 : 2) | i3;
        } else {
            f3 = f2;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            pr4Var2 = pr4Var;
            i5 |= wceVar2.h(pr4Var2) ? 32 : 16;
        } else {
            pr4Var2 = pr4Var;
        }
        if ((i3 & 384) == 0) {
            i6 = i2;
            i5 |= wceVar2.f(i6) ? 256 : 128;
        } else {
            i6 = i2;
        }
        byte b2 = 1;
        if ((i3 & 3072) == 0) {
            i5 |= wceVar2.i(true) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        int i9 = i4 & 32;
        if (i9 == 0) {
            if ((196608 & i3) == 0) {
                o7lVar2 = o7lVar;
                i5 |= wceVar2.h(o7lVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i7 = i4 & 64;
            if (i7 != 0) {
                if ((1572864 & i3) == 0) {
                    function3 = function2;
                    if (wceVar2.j(function3)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i5 |= i8;
                }
                if ((599187 & i5) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i5 & 1, z)) {
                    if (i9 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i7 != 0) {
                        objO3 = wceVar2.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qhv((byte) 27);
                            wceVar2.R0(objO3);
                        }
                        function5 = (Function1) objO3;
                    } else {
                        function5 = function3;
                    }
                    if ((i5 & 14) == 4) {
                        objArr = true;
                    } else {
                        objArr = false;
                    }
                    objO0 = wceVar2.o0();
                    if (objArr == true || objO0 == pk5Var) {
                        objO0 = b.a(f3);
                        wceVar2.R0(objO0);
                    }
                    fqwVar = (fqw) objO0;
                    float fG = fqwVar.g();
                    boolean zH = wceVar2.h(fqwVar);
                    if ((3670016 & i5) == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | zH;
                    objO1 = wceVar2.o0();
                    if (z3 || objO1 == pk5Var) {
                        objO1 = new xzu(function5, fqwVar, b2);
                        wceVar2.R0(objO1);
                    }
                    Function1 function6 = (Function1) objO1;
                    o7l o7lVarB = u2j.B(o7lVar4, new tiw(), wceVar2, (i5 >> 15) & 14);
                    z4 = ((i5 & 57344) != 16384 ? (byte) 0 : (byte) 1) | (wceVar2.h(fqwVar) ? 1 : 0);
                    objO2 = wceVar2.o0();
                    if (z4 == 0 || objO2 == pk5Var) {
                        objO2 = new ycv((Object) function1, (Object) fqwVar, (byte) 11);
                        wceVar2.R0(objO2);
                    }
                    Function0 function0 = (Function0) objO2;
                    mx8 mx8Var = zfx.a;
                    long jD = e19.d.d(wceVar2);
                    c09 c09Var = c09.d;
                    long jD2 = c09Var.d(wceVar2);
                    hz8 hz8Var = hz8.d;
                    qq8 qq8VarO = lwi.O(jD, jD2, hz8Var.d(wceVar2), c09Var.d(wceVar2), hz8Var.d(wceVar2), wceVar2, 818);
                    wceVar = wceVar2;
                    int i10 = i5 & 7168;
                    int i11 = i5 << 9;
                    rjw.e(fG, function6, o7lVarB, pr4Var2, i6, function0, qq8VarO, wceVar, i10 | (i11 & 57344) | (i11 & 458752));
                    o7lVar3 = o7lVar4;
                    function4 = function5;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    function4 = function3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final float f4 = f3;
                    f6sVarE.d = new Function2() { // from class: siw
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.K(f4, pr4Var, i2, function1, o7lVar3, function4, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i5 |= 1572864;
            function3 = function2;
            if ((599187 & i5) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i5 & 1, z)) {
                if (i9 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i7 != 0) {
                    objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qhv((byte) 27);
                        wceVar2.R0(objO3);
                    }
                    function5 = (Function1) objO3;
                } else {
                    function5 = function3;
                }
                if ((i5 & 14) == 4) {
                    objArr = true;
                } else {
                    objArr = false;
                }
                objO0 = wceVar2.o0();
                if (objArr == true) {
                    objO0 = b.a(f3);
                    wceVar2.R0(objO0);
                } else {
                    objO0 = b.a(f3);
                    wceVar2.R0(objO0);
                }
                fqwVar = (fqw) objO0;
                float fG2 = fqwVar.g();
                boolean zH2 = wceVar2.h(fqwVar);
                if ((3670016 & i5) == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zH2;
                objO1 = wceVar2.o0();
                if (z3) {
                    objO1 = new xzu(function5, fqwVar, b2);
                    wceVar2.R0(objO1);
                } else {
                    objO1 = new xzu(function5, fqwVar, b2);
                    wceVar2.R0(objO1);
                }
                Function1 function7 = (Function1) objO1;
                o7l o7lVarB2 = u2j.B(o7lVar4, new tiw(), wceVar2, (i5 >> 15) & 14);
                z4 = ((i5 & 57344) != 16384 ? (byte) 0 : (byte) 1) | (wceVar2.h(fqwVar) ? 1 : 0);
                objO2 = wceVar2.o0();
                if (z4 == 0) {
                    objO2 = new ycv((Object) function1, (Object) fqwVar, (byte) 11);
                    wceVar2.R0(objO2);
                } else {
                    objO2 = new ycv((Object) function1, (Object) fqwVar, (byte) 11);
                    wceVar2.R0(objO2);
                }
                Function0 function8 = (Function0) objO2;
                mx8 mx8Var2 = zfx.a;
                long jD3 = e19.d.d(wceVar2);
                c09 c09Var2 = c09.d;
                long jD4 = c09Var2.d(wceVar2);
                hz8 hz8Var2 = hz8.d;
                qq8 qq8VarO2 = lwi.O(jD3, jD4, hz8Var2.d(wceVar2), c09Var2.d(wceVar2), hz8Var2.d(wceVar2), wceVar2, 818);
                wceVar = wceVar2;
                int i12 = i5 & 7168;
                int i13 = i5 << 9;
                rjw.e(fG2, function7, o7lVarB2, pr4Var2, i6, function8, qq8VarO2, wceVar, i12 | (i13 & 57344) | (i13 & 458752));
                o7lVar3 = o7lVar4;
                function4 = function5;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar3 = o7lVar2;
                function4 = function3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final float f5 = f3;
                f6sVarE.d = new Function2() { // from class: siw
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.K(f5, pr4Var, i2, function1, o7lVar3, function4, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 196608;
        o7lVar2 = o7lVar;
        i7 = i4 & 64;
        if (i7 != 0) {
            if ((1572864 & i3) == 0) {
                function3 = function2;
                if (wceVar2.j(function3)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i5 |= i8;
            }
            if ((599187 & i5) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i5 & 1, z)) {
                if (i9 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i7 != 0) {
                    objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qhv((byte) 27);
                        wceVar2.R0(objO3);
                    }
                    function5 = (Function1) objO3;
                } else {
                    function5 = function3;
                }
                if ((i5 & 14) == 4) {
                    objArr = true;
                } else {
                    objArr = false;
                }
                objO0 = wceVar2.o0();
                if (objArr == true) {
                    objO0 = b.a(f3);
                    wceVar2.R0(objO0);
                } else {
                    objO0 = b.a(f3);
                    wceVar2.R0(objO0);
                }
                fqwVar = (fqw) objO0;
                float fG3 = fqwVar.g();
                boolean zH3 = wceVar2.h(fqwVar);
                if ((3670016 & i5) == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zH3;
                objO1 = wceVar2.o0();
                if (z3) {
                    objO1 = new xzu(function5, fqwVar, b2);
                    wceVar2.R0(objO1);
                } else {
                    objO1 = new xzu(function5, fqwVar, b2);
                    wceVar2.R0(objO1);
                }
                Function1 function9 = (Function1) objO1;
                o7l o7lVarB3 = u2j.B(o7lVar4, new tiw(), wceVar2, (i5 >> 15) & 14);
                z4 = ((i5 & 57344) != 16384 ? (byte) 0 : (byte) 1) | (wceVar2.h(fqwVar) ? 1 : 0);
                objO2 = wceVar2.o0();
                if (z4 == 0) {
                    objO2 = new ycv((Object) function1, (Object) fqwVar, (byte) 11);
                    wceVar2.R0(objO2);
                } else {
                    objO2 = new ycv((Object) function1, (Object) fqwVar, (byte) 11);
                    wceVar2.R0(objO2);
                }
                Function0 function10 = (Function0) objO2;
                mx8 mx8Var3 = zfx.a;
                long jD5 = e19.d.d(wceVar2);
                c09 c09Var3 = c09.d;
                long jD6 = c09Var3.d(wceVar2);
                hz8 hz8Var3 = hz8.d;
                qq8 qq8VarO3 = lwi.O(jD5, jD6, hz8Var3.d(wceVar2), c09Var3.d(wceVar2), hz8Var3.d(wceVar2), wceVar2, 818);
                wceVar = wceVar2;
                int i14 = i5 & 7168;
                int i15 = i5 << 9;
                rjw.e(fG3, function9, o7lVarB3, pr4Var2, i6, function10, qq8VarO3, wceVar, i14 | (i15 & 57344) | (i15 & 458752));
                o7lVar3 = o7lVar4;
                function4 = function5;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar3 = o7lVar2;
                function4 = function3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final float f6 = f3;
                f6sVarE.d = new Function2() { // from class: siw
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.K(f6, pr4Var, i2, function1, o7lVar3, function4, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 1572864;
        function3 = function2;
        if ((599187 & i5) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i5 & 1, z)) {
            if (i9 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            pk5Var = qk5.a;
            if (i7 != 0) {
                objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    objO3 = new qhv((byte) 27);
                    wceVar2.R0(objO3);
                }
                function5 = (Function1) objO3;
            } else {
                function5 = function3;
            }
            if ((i5 & 14) == 4) {
                objArr = true;
            } else {
                objArr = false;
            }
            objO0 = wceVar2.o0();
            if (objArr == true) {
                objO0 = b.a(f3);
                wceVar2.R0(objO0);
            } else {
                objO0 = b.a(f3);
                wceVar2.R0(objO0);
            }
            fqwVar = (fqw) objO0;
            float fG4 = fqwVar.g();
            boolean zH4 = wceVar2.h(fqwVar);
            if ((3670016 & i5) == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | zH4;
            objO1 = wceVar2.o0();
            if (z3) {
                objO1 = new xzu(function5, fqwVar, b2);
                wceVar2.R0(objO1);
            } else {
                objO1 = new xzu(function5, fqwVar, b2);
                wceVar2.R0(objO1);
            }
            Function1 function11 = (Function1) objO1;
            o7l o7lVarB4 = u2j.B(o7lVar4, new tiw(), wceVar2, (i5 >> 15) & 14);
            z4 = ((i5 & 57344) != 16384 ? (byte) 0 : (byte) 1) | (wceVar2.h(fqwVar) ? 1 : 0);
            objO2 = wceVar2.o0();
            if (z4 == 0) {
                objO2 = new ycv((Object) function1, (Object) fqwVar, (byte) 11);
                wceVar2.R0(objO2);
            } else {
                objO2 = new ycv((Object) function1, (Object) fqwVar, (byte) 11);
                wceVar2.R0(objO2);
            }
            Function0 function12 = (Function0) objO2;
            mx8 mx8Var4 = zfx.a;
            long jD7 = e19.d.d(wceVar2);
            c09 c09Var4 = c09.d;
            long jD8 = c09Var4.d(wceVar2);
            hz8 hz8Var4 = hz8.d;
            qq8 qq8VarO4 = lwi.O(jD7, jD8, hz8Var4.d(wceVar2), c09Var4.d(wceVar2), hz8Var4.d(wceVar2), wceVar2, 818);
            wceVar = wceVar2;
            int i16 = i5 & 7168;
            int i17 = i5 << 9;
            rjw.e(fG4, function11, o7lVarB4, pr4Var2, i6, function12, qq8VarO4, wceVar, i16 | (i17 & 57344) | (i17 & 458752));
            o7lVar3 = o7lVar4;
            function4 = function5;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar3 = o7lVar2;
            function4 = function3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final float f7 = f3;
            f6sVarE.d = new Function2() { // from class: siw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.K(f7, pr4Var, i2, function1, o7lVar3, function4, (rk5) obj, p45.i0(i3 | 1), i4);
                    return Unit.a;
                }
            };
        }
    }

    public wgj L(a aVar) {
        String str = aVar.p;
        if (str != null) {
            byte b2 = 1;
            byte b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new oo1(b3);
                case "application/x-icy":
                    return new k9g();
                case "application/id3":
                    return new q9g(null);
                case "application/x-emsg":
                    return new oo1(b2);
                case "application/x-scte35":
                    return new fxw();
            }
        }
        k530.l(rr4.l("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    public void M(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1303396629);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.j(function0) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            vlf.j.x(new w8g(R.drawable.ic_denali_layers), uq50.d0(wceVar, R.string.tile_layer_selector_title_plural), null, u2j.C(o7lVar, "layer_selection_button", wceVar), false, a8g.MEDIUM, null, y7g.b, function0, wceVar, ((i3 << 24) & 234881024) | 12779904, 80);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) this, (Object) function0, (Object) o7lVar, i2, (byte) 19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017c  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:115:0x022a  */
    /* JADX WARN: Code duplicated, block: B:117:0x022e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0233  */
    /* JADX WARN: Code duplicated, block: B:123:0x0245  */
    /* JADX WARN: Code duplicated, block: B:125:0x0249  */
    /* JADX WARN: Code duplicated, block: B:126:0x024c  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:130:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:137:0x031e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x0320  */
    /* JADX WARN: Code duplicated, block: B:141:0x0351  */
    /* JADX WARN: Code duplicated, block: B:142:0x0355  */
    /* JADX WARN: Code duplicated, block: B:146:0x038a  */
    /* JADX WARN: Code duplicated, block: B:148:0x0392  */
    /* JADX WARN: Code duplicated, block: B:150:0x03a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:156:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:157:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:160:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:161:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:164:0x03dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:172:0x0437  */
    /* JADX WARN: Code duplicated, block: B:175:0x0449  */
    /* JADX WARN: Code duplicated, block: B:178:0x041e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00df  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x011e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0126  */
    /* JADX WARN: Code duplicated, block: B:90:0x013a  */
    /* JADX WARN: Code duplicated, block: B:93:0x014c  */
    /* JADX WARN: Code duplicated, block: B:94:0x015a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0174 A[ADDED_TO_REGION] */
    public void N(tfg tfgVar, final int i2, final Function1 function1, o7l o7lVar, boolean z, boolean z2, boolean z3, zyu zyuVar, rk5 rk5Var, final int i3, final int i4) {
        int i5;
        o7l o7lVar2;
        int i6;
        int i7;
        boolean z4;
        int i8;
        int i9;
        boolean z5;
        int i10;
        boolean z6;
        wce wceVar;
        final boolean z7;
        final zyu zyuVar2;
        final o7l o7lVar3;
        final boolean z8;
        final boolean z9;
        f6s f6sVarE;
        int i11;
        l7l l7lVar;
        zyu zyuVarL;
        int i12;
        boolean z10;
        boolean z11;
        Object objO0;
        pk5 pk5Var;
        ndv ndvVar;
        Object objO1;
        hb1 hb1Var;
        boolean z12;
        Object objO2;
        hb1 hb1Var2;
        Object objO3;
        uhl uhlVar;
        boolean zH;
        Object objO4;
        hb1 hb1Var3;
        hb1 hb1Var4;
        float fFloatValue;
        float fFloatValue2;
        boolean z13;
        long jD;
        long jD2;
        long j2;
        int i13;
        sqw sqwVar;
        long jD3;
        int i14;
        vz4 vz4Var;
        long j3;
        vz4 vz4Var2;
        long j4;
        rci rciVarC;
        o7l o7lVarX;
        boolean zH2;
        Object objO5;
        boolean z14;
        boolean zG;
        Object objO6;
        vuh vuhVar;
        Iterator it;
        int i15;
        Object next;
        int i16;
        int i17;
        boolean zF;
        Object objO7;
        sqw sqwVar2;
        boolean z15;
        boolean z16;
        boolean zF2;
        Object objO8;
        char c2;
        final tfg tfgVar2 = tfgVar;
        tfgVar2.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1516448663);
        if ((i3 & 6) == 0) {
            i5 = (wceVar2.h(tfgVar2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar2.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar2.j(function1) ? 256 : 128;
        }
        int i18 = i4 & 8;
        if (i18 == 0) {
            if ((i3 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i5 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            i6 = i5 | 24576;
            i7 = i4 & 32;
            if (i7 != 0) {
                if ((196608 & i3) == 0) {
                    z4 = z2;
                    if (wceVar2.i(z4)) {
                        i8 = 131072;
                    } else {
                        i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i8;
                }
                i9 = i4 & 64;
                if (i9 != 0) {
                    if ((1572864 & i3) == 0) {
                        z5 = z3;
                        if (wceVar2.i(z5)) {
                            i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i10 = 524288;
                        }
                        i6 |= i10;
                    }
                    if ((12582912 & i3) == 0) {
                        i6 |= 4194304;
                    }
                    if ((4793491 & i6) != 4793490) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (wceVar2.t0(i6 & 1, z6)) {
                        wceVar2.y0();
                        i11 = i3 & 1;
                        l7lVar = l7l.b;
                        if (i11 != 0 || wceVar2.R()) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            if (i7 != 0) {
                                z4 = false;
                            }
                            if (i9 != 0) {
                                z5 = false;
                            }
                            zyuVarL = szr.L(wceVar2);
                            i12 = i6 & (-29360129);
                            z10 = z5;
                            z11 = true;
                        } else {
                            wceVar2.w0();
                            i12 = i6 & (-29360129);
                            z10 = z5;
                            z11 = z;
                            zyuVarL = zyuVar;
                        }
                        wceVar2.x();
                        objO0 = wceVar2.o0();
                        pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            objO0 = new sqw();
                            wceVar2.R0(objO0);
                        }
                        sqw sqwVar3 = (sqw) objO0;
                        j39 j39Var = (j39) wceVar2.n(lm5.h);
                        owt owtVar = qdv.a;
                        int iX0 = (int) j39Var.x0(10.0f);
                        ndvVar = (ndv) sqwVar3.get(Integer.valueOf(i2));
                        if (ndvVar == null) {
                            ndvVar = ndv.c;
                        }
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = cn3.a(ndvVar.a);
                            wceVar2.R0(objO1);
                        }
                        hb1Var = (hb1) objO1;
                        z12 = z4;
                        objO2 = wceVar2.o0();
                        if (objO2 == pk5Var) {
                            objO2 = cn3.a(ndvVar.b);
                            wceVar2.R0(objO2);
                        }
                        hb1Var2 = (hb1) objO2;
                        objO3 = wceVar2.o0();
                        if (objO3 == pk5Var) {
                            objO3 = b.d(Boolean.FALSE, vlf.t);
                            wceVar2.R0(objO3);
                        }
                        uhlVar = (uhl) objO3;
                        zH = wceVar2.h(ndvVar) | wceVar2.j(hb1Var) | wceVar2.j(hb1Var2);
                        objO4 = wceVar2.o0();
                        if (!zH || objO4 == pk5Var) {
                            hb1Var3 = hb1Var2;
                            hb1Var4 = hb1Var;
                            objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                            wceVar2.R0(objO4);
                        } else {
                            hb1Var3 = hb1Var2;
                            hb1Var4 = hb1Var;
                        }
                        isg.k(wceVar2, ndvVar, (Function2) objO4);
                        fFloatValue = ((Number) hb1Var4.e()).floatValue();
                        fFloatValue2 = ((Number) hb1Var3.e()).floatValue();
                        if (z12) {
                            wceVar2.F0(2057909918);
                            mx8 mx8Var = zfx.a;
                            jD = py8.d.d(wceVar2);
                            z13 = false;
                            wceVar2.w(false);
                        } else {
                            z13 = false;
                            wceVar2.F0(2057992285);
                            mx8 mx8Var2 = zfx.a;
                            jD = vy8.d.d(wceVar2);
                            wceVar2.w(false);
                        }
                        long j5 = jD;
                        if (z10) {
                            wceVar2.F0(1313318759);
                            jD2 = c09.d.d(wceVar2);
                            wceVar2.w(z13);
                        } else if (z12) {
                            wceVar2.F0(1313321351);
                            jD2 = wy8.d.d(wceVar2);
                            wceVar2.w(z13);
                        } else {
                            wceVar2.F0(1313323719);
                            jD2 = py8.d.d(wceVar2);
                            wceVar2.w(z13);
                        }
                        j2 = jD2;
                        i13 = i12;
                        sqwVar = sqwVar3;
                        jD3 = py8.d.d(wceVar2);
                        d19 d19Var = d19.d;
                        i14 = iX0;
                        vz4Var = new vz4(d19Var.d(wceVar2));
                        if (!zyuVarL.c()) {
                            vz4Var = null;
                        }
                        if (vz4Var != null) {
                            j3 = vz4Var.a;
                        } else {
                            j3 = jD3;
                        }
                        vz4Var2 = new vz4(d19Var.d(wceVar2));
                        if (!zyuVarL.d()) {
                            vz4Var2 = null;
                        }
                        if (vz4Var2 != null) {
                            j4 = vz4Var2.a;
                        } else {
                            j4 = jD3;
                        }
                        rciVarC = ofj.C(new Pair[]{new Pair(Float.valueOf(0.0f), new vz4(j3)), new Pair(Float.valueOf(0.3f), new vz4(jD3)), new Pair(Float.valueOf(0.7f), new vz4(jD3)), new Pair(Float.valueOf(1.0f), new vz4(j4))});
                        j42 j42Var = new j42(4.0f, true, new b31((byte) 25));
                        o7l o7lVarU0 = ut3.u0(o7lVar2, czg.Min);
                        if (z11 != 0) {
                            o7lVarX = phw.e(l7lVar, 1.0f);
                        } else {
                            o7lVarX = phw.x(l7lVar, 3);
                        }
                        o7l o7lVarB0 = ln1.b0(yg8.n(yhv.c(o7lVarU0.d(o7lVarX), false, new gru((byte) 23)), j5, qdv.a), 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, 458751);
                        zH2 = wceVar2.h(rciVarC);
                        objO5 = wceVar2.o0();
                        if (zH2 || objO5 == pk5Var) {
                            objO5 = new kiu(rciVarC, HttpConstants.CR);
                            wceVar2.R0(objO5);
                        }
                        o7l o7lVarF0 = ut3.F0(yg8.z(o7lVarB0, (Function1) objO5), 4.0f);
                        z14 = true;
                        o7l o7lVarQ = szr.Q(o7lVarF0, zyuVarL, true, false);
                        zG = wceVar2.g(j2) | wceVar2.e(fFloatValue) | wceVar2.e(fFloatValue2);
                        objO6 = wceVar2.o0();
                        if (zG || objO6 == pk5Var) {
                            objO6 = new tt(j2, fFloatValue, fFloatValue2);
                            wceVar2.R0(objO6);
                        }
                        o7l o7lVarX2 = yg8.x(o7lVarQ, (Function1) objO6);
                        idu iduVarA = hdu.a(j42Var, jy9.l, wceVar2, 6);
                        int iHashCode = Long.hashCode(wceVar2.T);
                        q2q q2qVarP = wceVar2.p();
                        o7l o7lVarF = e78.F(wceVar2, o7lVarX2);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, iduVarA, ik5.g);
                        h7z.f(wceVar2, q2qVarP, ik5.f);
                        h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                        h7z.e(wceVar2, ik5.k);
                        h7z.f(wceVar2, o7lVarF, ik5.d);
                        wceVar2.F0(464941130);
                        tfgVar2 = tfgVar;
                        it = tfgVar2.b.iterator();
                        i15 = 0;
                        while (it.hasNext()) {
                            next = it.next();
                            i16 = i15 + 1;
                            if (i15 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            mbv mbvVar = (mbv) next;
                            i17 = i14;
                            zF = wceVar2.f(i15) | wceVar2.f(i17);
                            objO7 = wceVar2.o0();
                            if (!zF || objO7 == pk5Var) {
                                sqwVar2 = sqwVar;
                                objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                                wceVar2.R0(objO7);
                            } else {
                                sqwVar2 = sqwVar;
                            }
                            o7l o7lVarF2 = eo1.F(l7lVar, (Function1) objO7);
                            sqw sqwVar4 = sqwVar2;
                            if (i15 == i2) {
                                z15 = z14;
                            } else {
                                z15 = false;
                            }
                            Iterator it2 = it;
                            if ((i13 & 896) == 256) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            zF2 = z16 | wceVar2.f(i15);
                            objO8 = wceVar2.o0();
                            if (!zF2 || objO8 == pk5Var) {
                                c2 = 3;
                                objO8 = new wth(function1, i15, (byte) 3);
                                wceVar2.R0(objO8);
                            } else {
                                c2 = 3;
                            }
                            wce wceVar3 = wceVar2;
                            q.H(z11, z15, (Function0) objO8, mbvVar, o7lVarF2, z10, wceVar3, 12582918 | ((i13 >> 9) & SyslogConstants.LOG_ALERT) | (i13 & 3670016));
                            l7lVar = l7lVar;
                            i14 = i17;
                            pk5Var = pk5Var;
                            wceVar2 = wceVar3;
                            it = it2;
                            z14 = true;
                            i15 = i16;
                            sqwVar = sqwVar4;
                        }
                        wceVar = wceVar2;
                        wceVar.w(false);
                        wceVar.w(z14);
                        zyuVar2 = zyuVarL;
                        o7lVar3 = o7lVar2;
                        z7 = z11;
                        z8 = z10;
                        z9 = z12;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        z7 = z;
                        zyuVar2 = zyuVar;
                        o7lVar3 = o7lVar2;
                        z8 = z5;
                        z9 = z4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: mdv
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                this.b.N(tfgVar2, i2, function1, o7lVar3, z7, z9, z8, zyuVar2, (rk5) obj, p45.i0(i3 | 1), i4);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 1572864;
                z5 = z3;
                if ((12582912 & i3) == 0) {
                    i6 |= 4194304;
                }
                if ((4793491 & i6) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (wceVar2.t0(i6 & 1, z6)) {
                    wceVar2.y0();
                    i11 = i3 & 1;
                    l7lVar = l7l.b;
                    if (i11 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i7 != 0) {
                            z4 = false;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        zyuVarL = szr.L(wceVar2);
                        i12 = i6 & (-29360129);
                        z10 = z5;
                        z11 = true;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i7 != 0) {
                            z4 = false;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        zyuVarL = szr.L(wceVar2);
                        i12 = i6 & (-29360129);
                        z10 = z5;
                        z11 = true;
                    }
                    wceVar2.x();
                    objO0 = wceVar2.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = new sqw();
                        wceVar2.R0(objO0);
                    }
                    sqw sqwVar5 = (sqw) objO0;
                    j39 j39Var2 = (j39) wceVar2.n(lm5.h);
                    owt owtVar2 = qdv.a;
                    int iX1 = (int) j39Var2.x0(10.0f);
                    ndvVar = (ndv) sqwVar5.get(Integer.valueOf(i2));
                    if (ndvVar == null) {
                        ndvVar = ndv.c;
                    }
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = cn3.a(ndvVar.a);
                        wceVar2.R0(objO1);
                    }
                    hb1Var = (hb1) objO1;
                    z12 = z4;
                    objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = cn3.a(ndvVar.b);
                        wceVar2.R0(objO2);
                    }
                    hb1Var2 = (hb1) objO2;
                    objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = b.d(Boolean.FALSE, vlf.t);
                        wceVar2.R0(objO3);
                    }
                    uhlVar = (uhl) objO3;
                    zH = wceVar2.h(ndvVar) | wceVar2.j(hb1Var) | wceVar2.j(hb1Var2);
                    objO4 = wceVar2.o0();
                    if (zH) {
                        hb1Var3 = hb1Var2;
                        hb1Var4 = hb1Var;
                        objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                        wceVar2.R0(objO4);
                    } else {
                        hb1Var3 = hb1Var2;
                        hb1Var4 = hb1Var;
                        objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                        wceVar2.R0(objO4);
                    }
                    isg.k(wceVar2, ndvVar, (Function2) objO4);
                    fFloatValue = ((Number) hb1Var4.e()).floatValue();
                    fFloatValue2 = ((Number) hb1Var3.e()).floatValue();
                    if (z12) {
                        wceVar2.F0(2057909918);
                        mx8 mx8Var3 = zfx.a;
                        jD = py8.d.d(wceVar2);
                        z13 = false;
                        wceVar2.w(false);
                    } else {
                        z13 = false;
                        wceVar2.F0(2057992285);
                        mx8 mx8Var4 = zfx.a;
                        jD = vy8.d.d(wceVar2);
                        wceVar2.w(false);
                    }
                    long j6 = jD;
                    if (z10) {
                        wceVar2.F0(1313318759);
                        jD2 = c09.d.d(wceVar2);
                        wceVar2.w(z13);
                    } else if (z12) {
                        wceVar2.F0(1313321351);
                        jD2 = wy8.d.d(wceVar2);
                        wceVar2.w(z13);
                    } else {
                        wceVar2.F0(1313323719);
                        jD2 = py8.d.d(wceVar2);
                        wceVar2.w(z13);
                    }
                    j2 = jD2;
                    i13 = i12;
                    sqwVar = sqwVar5;
                    jD3 = py8.d.d(wceVar2);
                    d19 d19Var2 = d19.d;
                    i14 = iX1;
                    vz4Var = new vz4(d19Var2.d(wceVar2));
                    if (!zyuVarL.c()) {
                        vz4Var = null;
                    }
                    if (vz4Var != null) {
                        j3 = vz4Var.a;
                    } else {
                        j3 = jD3;
                    }
                    vz4Var2 = new vz4(d19Var2.d(wceVar2));
                    if (!zyuVarL.d()) {
                        vz4Var2 = null;
                    }
                    if (vz4Var2 != null) {
                        j4 = vz4Var2.a;
                    } else {
                        j4 = jD3;
                    }
                    rciVarC = ofj.C(new Pair[]{new Pair(Float.valueOf(0.0f), new vz4(j3)), new Pair(Float.valueOf(0.3f), new vz4(jD3)), new Pair(Float.valueOf(0.7f), new vz4(jD3)), new Pair(Float.valueOf(1.0f), new vz4(j4))});
                    j42 j42Var2 = new j42(4.0f, true, new b31((byte) 25));
                    o7l o7lVarU1 = ut3.u0(o7lVar2, czg.Min);
                    if (z11 != 0) {
                        o7lVarX = phw.e(l7lVar, 1.0f);
                    } else {
                        o7lVarX = phw.x(l7lVar, 3);
                    }
                    o7l o7lVarB1 = ln1.b0(yg8.n(yhv.c(o7lVarU1.d(o7lVarX), false, new gru((byte) 23)), j6, qdv.a), 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, 458751);
                    zH2 = wceVar2.h(rciVarC);
                    objO5 = wceVar2.o0();
                    if (zH2) {
                        objO5 = new kiu(rciVarC, HttpConstants.CR);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kiu(rciVarC, HttpConstants.CR);
                        wceVar2.R0(objO5);
                    }
                    o7l o7lVarF1 = ut3.F0(yg8.z(o7lVarB1, (Function1) objO5), 4.0f);
                    z14 = true;
                    o7l o7lVarQ2 = szr.Q(o7lVarF1, zyuVarL, true, false);
                    zG = wceVar2.g(j2) | wceVar2.e(fFloatValue) | wceVar2.e(fFloatValue2);
                    objO6 = wceVar2.o0();
                    if (zG) {
                        objO6 = new tt(j2, fFloatValue, fFloatValue2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new tt(j2, fFloatValue, fFloatValue2);
                        wceVar2.R0(objO6);
                    }
                    o7l o7lVarX3 = yg8.x(o7lVarQ2, (Function1) objO6);
                    idu iduVarA2 = hdu.a(j42Var2, jy9.l, wceVar2, 6);
                    int iHashCode2 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF3 = e78.F(wceVar2, o7lVarX3);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA2, ik5.g);
                    h7z.f(wceVar2, q2qVarP2, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF3, ik5.d);
                    wceVar2.F0(464941130);
                    tfgVar2 = tfgVar;
                    it = tfgVar2.b.iterator();
                    i15 = 0;
                    while (it.hasNext()) {
                        next = it.next();
                        i16 = i15 + 1;
                        if (i15 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        mbv mbvVar2 = (mbv) next;
                        i17 = i14;
                        zF = wceVar2.f(i15) | wceVar2.f(i17);
                        objO7 = wceVar2.o0();
                        if (zF) {
                            sqwVar2 = sqwVar;
                            objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                            wceVar2.R0(objO7);
                        } else {
                            sqwVar2 = sqwVar;
                            objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                            wceVar2.R0(objO7);
                        }
                        o7l o7lVarF4 = eo1.F(l7lVar, (Function1) objO7);
                        sqw sqwVar6 = sqwVar2;
                        if (i15 == i2) {
                            z15 = z14;
                        } else {
                            z15 = false;
                        }
                        Iterator it3 = it;
                        if ((i13 & 896) == 256) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zF2 = z16 | wceVar2.f(i15);
                        objO8 = wceVar2.o0();
                        if (zF2) {
                            c2 = 3;
                            objO8 = new wth(function1, i15, (byte) 3);
                            wceVar2.R0(objO8);
                        } else {
                            c2 = 3;
                            objO8 = new wth(function1, i15, (byte) 3);
                            wceVar2.R0(objO8);
                        }
                        wce wceVar4 = wceVar2;
                        q.H(z11, z15, (Function0) objO8, mbvVar2, o7lVarF4, z10, wceVar4, 12582918 | ((i13 >> 9) & SyslogConstants.LOG_ALERT) | (i13 & 3670016));
                        l7lVar = l7lVar;
                        i14 = i17;
                        pk5Var = pk5Var;
                        wceVar2 = wceVar4;
                        it = it3;
                        z14 = true;
                        i15 = i16;
                        sqwVar = sqwVar6;
                    }
                    wceVar = wceVar2;
                    wceVar.w(false);
                    wceVar.w(z14);
                    zyuVar2 = zyuVarL;
                    o7lVar3 = o7lVar2;
                    z7 = z11;
                    z8 = z10;
                    z9 = z12;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    z7 = z;
                    zyuVar2 = zyuVar;
                    o7lVar3 = o7lVar2;
                    z8 = z5;
                    z9 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: mdv
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.N(tfgVar2, i2, function1, o7lVar3, z7, z9, z8, zyuVar2, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 = 221184 | i5;
            z4 = z2;
            i9 = i4 & 64;
            if (i9 != 0) {
                if ((1572864 & i3) == 0) {
                    z5 = z3;
                    if (wceVar2.i(z5)) {
                        i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i10 = 524288;
                    }
                    i6 |= i10;
                }
                if ((12582912 & i3) == 0) {
                    i6 |= 4194304;
                }
                if ((4793491 & i6) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (wceVar2.t0(i6 & 1, z6)) {
                    wceVar2.y0();
                    i11 = i3 & 1;
                    l7lVar = l7l.b;
                    if (i11 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i7 != 0) {
                            z4 = false;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        zyuVarL = szr.L(wceVar2);
                        i12 = i6 & (-29360129);
                        z10 = z5;
                        z11 = true;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i7 != 0) {
                            z4 = false;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        zyuVarL = szr.L(wceVar2);
                        i12 = i6 & (-29360129);
                        z10 = z5;
                        z11 = true;
                    }
                    wceVar2.x();
                    objO0 = wceVar2.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = new sqw();
                        wceVar2.R0(objO0);
                    }
                    sqw sqwVar7 = (sqw) objO0;
                    j39 j39Var3 = (j39) wceVar2.n(lm5.h);
                    owt owtVar3 = qdv.a;
                    int iX2 = (int) j39Var3.x0(10.0f);
                    ndvVar = (ndv) sqwVar7.get(Integer.valueOf(i2));
                    if (ndvVar == null) {
                        ndvVar = ndv.c;
                    }
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = cn3.a(ndvVar.a);
                        wceVar2.R0(objO1);
                    }
                    hb1Var = (hb1) objO1;
                    z12 = z4;
                    objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = cn3.a(ndvVar.b);
                        wceVar2.R0(objO2);
                    }
                    hb1Var2 = (hb1) objO2;
                    objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = b.d(Boolean.FALSE, vlf.t);
                        wceVar2.R0(objO3);
                    }
                    uhlVar = (uhl) objO3;
                    zH = wceVar2.h(ndvVar) | wceVar2.j(hb1Var) | wceVar2.j(hb1Var2);
                    objO4 = wceVar2.o0();
                    if (zH) {
                        hb1Var3 = hb1Var2;
                        hb1Var4 = hb1Var;
                        objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                        wceVar2.R0(objO4);
                    } else {
                        hb1Var3 = hb1Var2;
                        hb1Var4 = hb1Var;
                        objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                        wceVar2.R0(objO4);
                    }
                    isg.k(wceVar2, ndvVar, (Function2) objO4);
                    fFloatValue = ((Number) hb1Var4.e()).floatValue();
                    fFloatValue2 = ((Number) hb1Var3.e()).floatValue();
                    if (z12) {
                        wceVar2.F0(2057909918);
                        mx8 mx8Var5 = zfx.a;
                        jD = py8.d.d(wceVar2);
                        z13 = false;
                        wceVar2.w(false);
                    } else {
                        z13 = false;
                        wceVar2.F0(2057992285);
                        mx8 mx8Var6 = zfx.a;
                        jD = vy8.d.d(wceVar2);
                        wceVar2.w(false);
                    }
                    long j7 = jD;
                    if (z10) {
                        wceVar2.F0(1313318759);
                        jD2 = c09.d.d(wceVar2);
                        wceVar2.w(z13);
                    } else if (z12) {
                        wceVar2.F0(1313321351);
                        jD2 = wy8.d.d(wceVar2);
                        wceVar2.w(z13);
                    } else {
                        wceVar2.F0(1313323719);
                        jD2 = py8.d.d(wceVar2);
                        wceVar2.w(z13);
                    }
                    j2 = jD2;
                    i13 = i12;
                    sqwVar = sqwVar7;
                    jD3 = py8.d.d(wceVar2);
                    d19 d19Var3 = d19.d;
                    i14 = iX2;
                    vz4Var = new vz4(d19Var3.d(wceVar2));
                    if (!zyuVarL.c()) {
                        vz4Var = null;
                    }
                    if (vz4Var != null) {
                        j3 = vz4Var.a;
                    } else {
                        j3 = jD3;
                    }
                    vz4Var2 = new vz4(d19Var3.d(wceVar2));
                    if (!zyuVarL.d()) {
                        vz4Var2 = null;
                    }
                    if (vz4Var2 != null) {
                        j4 = vz4Var2.a;
                    } else {
                        j4 = jD3;
                    }
                    rciVarC = ofj.C(new Pair[]{new Pair(Float.valueOf(0.0f), new vz4(j3)), new Pair(Float.valueOf(0.3f), new vz4(jD3)), new Pair(Float.valueOf(0.7f), new vz4(jD3)), new Pair(Float.valueOf(1.0f), new vz4(j4))});
                    j42 j42Var3 = new j42(4.0f, true, new b31((byte) 25));
                    o7l o7lVarU2 = ut3.u0(o7lVar2, czg.Min);
                    if (z11 != 0) {
                        o7lVarX = phw.e(l7lVar, 1.0f);
                    } else {
                        o7lVarX = phw.x(l7lVar, 3);
                    }
                    o7l o7lVarB2 = ln1.b0(yg8.n(yhv.c(o7lVarU2.d(o7lVarX), false, new gru((byte) 23)), j7, qdv.a), 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, 458751);
                    zH2 = wceVar2.h(rciVarC);
                    objO5 = wceVar2.o0();
                    if (zH2) {
                        objO5 = new kiu(rciVarC, HttpConstants.CR);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kiu(rciVarC, HttpConstants.CR);
                        wceVar2.R0(objO5);
                    }
                    o7l o7lVarF5 = ut3.F0(yg8.z(o7lVarB2, (Function1) objO5), 4.0f);
                    z14 = true;
                    o7l o7lVarQ3 = szr.Q(o7lVarF5, zyuVarL, true, false);
                    zG = wceVar2.g(j2) | wceVar2.e(fFloatValue) | wceVar2.e(fFloatValue2);
                    objO6 = wceVar2.o0();
                    if (zG) {
                        objO6 = new tt(j2, fFloatValue, fFloatValue2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new tt(j2, fFloatValue, fFloatValue2);
                        wceVar2.R0(objO6);
                    }
                    o7l o7lVarX4 = yg8.x(o7lVarQ3, (Function1) objO6);
                    idu iduVarA3 = hdu.a(j42Var3, jy9.l, wceVar2, 6);
                    int iHashCode3 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP3 = wceVar2.p();
                    o7l o7lVarF6 = e78.F(wceVar2, o7lVarX4);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA3, ik5.g);
                    h7z.f(wceVar2, q2qVarP3, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF6, ik5.d);
                    wceVar2.F0(464941130);
                    tfgVar2 = tfgVar;
                    it = tfgVar2.b.iterator();
                    i15 = 0;
                    while (it.hasNext()) {
                        next = it.next();
                        i16 = i15 + 1;
                        if (i15 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        mbv mbvVar3 = (mbv) next;
                        i17 = i14;
                        zF = wceVar2.f(i15) | wceVar2.f(i17);
                        objO7 = wceVar2.o0();
                        if (zF) {
                            sqwVar2 = sqwVar;
                            objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                            wceVar2.R0(objO7);
                        } else {
                            sqwVar2 = sqwVar;
                            objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                            wceVar2.R0(objO7);
                        }
                        o7l o7lVarF7 = eo1.F(l7lVar, (Function1) objO7);
                        sqw sqwVar8 = sqwVar2;
                        if (i15 == i2) {
                            z15 = z14;
                        } else {
                            z15 = false;
                        }
                        Iterator it4 = it;
                        if ((i13 & 896) == 256) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zF2 = z16 | wceVar2.f(i15);
                        objO8 = wceVar2.o0();
                        if (zF2) {
                            c2 = 3;
                            objO8 = new wth(function1, i15, (byte) 3);
                            wceVar2.R0(objO8);
                        } else {
                            c2 = 3;
                            objO8 = new wth(function1, i15, (byte) 3);
                            wceVar2.R0(objO8);
                        }
                        wce wceVar5 = wceVar2;
                        q.H(z11, z15, (Function0) objO8, mbvVar3, o7lVarF7, z10, wceVar5, 12582918 | ((i13 >> 9) & SyslogConstants.LOG_ALERT) | (i13 & 3670016));
                        l7lVar = l7lVar;
                        i14 = i17;
                        pk5Var = pk5Var;
                        wceVar2 = wceVar5;
                        it = it4;
                        z14 = true;
                        i15 = i16;
                        sqwVar = sqwVar8;
                    }
                    wceVar = wceVar2;
                    wceVar.w(false);
                    wceVar.w(z14);
                    zyuVar2 = zyuVarL;
                    o7lVar3 = o7lVar2;
                    z7 = z11;
                    z8 = z10;
                    z9 = z12;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    z7 = z;
                    zyuVar2 = zyuVar;
                    o7lVar3 = o7lVar2;
                    z8 = z5;
                    z9 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: mdv
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.N(tfgVar2, i2, function1, o7lVar3, z7, z9, z8, zyuVar2, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 1572864;
            z5 = z3;
            if ((12582912 & i3) == 0) {
                i6 |= 4194304;
            }
            if ((4793491 & i6) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (wceVar2.t0(i6 & 1, z6)) {
                wceVar2.y0();
                i11 = i3 & 1;
                l7lVar = l7l.b;
                if (i11 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i7 != 0) {
                        z4 = false;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    zyuVarL = szr.L(wceVar2);
                    i12 = i6 & (-29360129);
                    z10 = z5;
                    z11 = true;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i7 != 0) {
                        z4 = false;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    zyuVarL = szr.L(wceVar2);
                    i12 = i6 & (-29360129);
                    z10 = z5;
                    z11 = true;
                }
                wceVar2.x();
                objO0 = wceVar2.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new sqw();
                    wceVar2.R0(objO0);
                }
                sqw sqwVar9 = (sqw) objO0;
                j39 j39Var4 = (j39) wceVar2.n(lm5.h);
                owt owtVar4 = qdv.a;
                int iX3 = (int) j39Var4.x0(10.0f);
                ndvVar = (ndv) sqwVar9.get(Integer.valueOf(i2));
                if (ndvVar == null) {
                    ndvVar = ndv.c;
                }
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = cn3.a(ndvVar.a);
                    wceVar2.R0(objO1);
                }
                hb1Var = (hb1) objO1;
                z12 = z4;
                objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = cn3.a(ndvVar.b);
                    wceVar2.R0(objO2);
                }
                hb1Var2 = (hb1) objO2;
                objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    objO3 = b.d(Boolean.FALSE, vlf.t);
                    wceVar2.R0(objO3);
                }
                uhlVar = (uhl) objO3;
                zH = wceVar2.h(ndvVar) | wceVar2.j(hb1Var) | wceVar2.j(hb1Var2);
                objO4 = wceVar2.o0();
                if (zH) {
                    hb1Var3 = hb1Var2;
                    hb1Var4 = hb1Var;
                    objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                    wceVar2.R0(objO4);
                } else {
                    hb1Var3 = hb1Var2;
                    hb1Var4 = hb1Var;
                    objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                    wceVar2.R0(objO4);
                }
                isg.k(wceVar2, ndvVar, (Function2) objO4);
                fFloatValue = ((Number) hb1Var4.e()).floatValue();
                fFloatValue2 = ((Number) hb1Var3.e()).floatValue();
                if (z12) {
                    wceVar2.F0(2057909918);
                    mx8 mx8Var7 = zfx.a;
                    jD = py8.d.d(wceVar2);
                    z13 = false;
                    wceVar2.w(false);
                } else {
                    z13 = false;
                    wceVar2.F0(2057992285);
                    mx8 mx8Var8 = zfx.a;
                    jD = vy8.d.d(wceVar2);
                    wceVar2.w(false);
                }
                long j8 = jD;
                if (z10) {
                    wceVar2.F0(1313318759);
                    jD2 = c09.d.d(wceVar2);
                    wceVar2.w(z13);
                } else if (z12) {
                    wceVar2.F0(1313321351);
                    jD2 = wy8.d.d(wceVar2);
                    wceVar2.w(z13);
                } else {
                    wceVar2.F0(1313323719);
                    jD2 = py8.d.d(wceVar2);
                    wceVar2.w(z13);
                }
                j2 = jD2;
                i13 = i12;
                sqwVar = sqwVar9;
                jD3 = py8.d.d(wceVar2);
                d19 d19Var4 = d19.d;
                i14 = iX3;
                vz4Var = new vz4(d19Var4.d(wceVar2));
                if (!zyuVarL.c()) {
                    vz4Var = null;
                }
                if (vz4Var != null) {
                    j3 = vz4Var.a;
                } else {
                    j3 = jD3;
                }
                vz4Var2 = new vz4(d19Var4.d(wceVar2));
                if (!zyuVarL.d()) {
                    vz4Var2 = null;
                }
                if (vz4Var2 != null) {
                    j4 = vz4Var2.a;
                } else {
                    j4 = jD3;
                }
                rciVarC = ofj.C(new Pair[]{new Pair(Float.valueOf(0.0f), new vz4(j3)), new Pair(Float.valueOf(0.3f), new vz4(jD3)), new Pair(Float.valueOf(0.7f), new vz4(jD3)), new Pair(Float.valueOf(1.0f), new vz4(j4))});
                j42 j42Var4 = new j42(4.0f, true, new b31((byte) 25));
                o7l o7lVarU3 = ut3.u0(o7lVar2, czg.Min);
                if (z11 != 0) {
                    o7lVarX = phw.e(l7lVar, 1.0f);
                } else {
                    o7lVarX = phw.x(l7lVar, 3);
                }
                o7l o7lVarB3 = ln1.b0(yg8.n(yhv.c(o7lVarU3.d(o7lVarX), false, new gru((byte) 23)), j8, qdv.a), 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, 458751);
                zH2 = wceVar2.h(rciVarC);
                objO5 = wceVar2.o0();
                if (zH2) {
                    objO5 = new kiu(rciVarC, HttpConstants.CR);
                    wceVar2.R0(objO5);
                } else {
                    objO5 = new kiu(rciVarC, HttpConstants.CR);
                    wceVar2.R0(objO5);
                }
                o7l o7lVarF8 = ut3.F0(yg8.z(o7lVarB3, (Function1) objO5), 4.0f);
                z14 = true;
                o7l o7lVarQ4 = szr.Q(o7lVarF8, zyuVarL, true, false);
                zG = wceVar2.g(j2) | wceVar2.e(fFloatValue) | wceVar2.e(fFloatValue2);
                objO6 = wceVar2.o0();
                if (zG) {
                    objO6 = new tt(j2, fFloatValue, fFloatValue2);
                    wceVar2.R0(objO6);
                } else {
                    objO6 = new tt(j2, fFloatValue, fFloatValue2);
                    wceVar2.R0(objO6);
                }
                o7l o7lVarX5 = yg8.x(o7lVarQ4, (Function1) objO6);
                idu iduVarA4 = hdu.a(j42Var4, jy9.l, wceVar2, 6);
                int iHashCode4 = Long.hashCode(wceVar2.T);
                q2q q2qVarP4 = wceVar2.p();
                o7l o7lVarF9 = e78.F(wceVar2, o7lVarX5);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA4, ik5.g);
                h7z.f(wceVar2, q2qVarP4, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode4), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF9, ik5.d);
                wceVar2.F0(464941130);
                tfgVar2 = tfgVar;
                it = tfgVar2.b.iterator();
                i15 = 0;
                while (it.hasNext()) {
                    next = it.next();
                    i16 = i15 + 1;
                    if (i15 >= 0) {
                        iz4.p();
                        throw null;
                    }
                    mbv mbvVar4 = (mbv) next;
                    i17 = i14;
                    zF = wceVar2.f(i15) | wceVar2.f(i17);
                    objO7 = wceVar2.o0();
                    if (zF) {
                        sqwVar2 = sqwVar;
                        objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                        wceVar2.R0(objO7);
                    } else {
                        sqwVar2 = sqwVar;
                        objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                        wceVar2.R0(objO7);
                    }
                    o7l o7lVarF10 = eo1.F(l7lVar, (Function1) objO7);
                    sqw sqwVar10 = sqwVar2;
                    if (i15 == i2) {
                        z15 = z14;
                    } else {
                        z15 = false;
                    }
                    Iterator it5 = it;
                    if ((i13 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zF2 = z16 | wceVar2.f(i15);
                    objO8 = wceVar2.o0();
                    if (zF2) {
                        c2 = 3;
                        objO8 = new wth(function1, i15, (byte) 3);
                        wceVar2.R0(objO8);
                    } else {
                        c2 = 3;
                        objO8 = new wth(function1, i15, (byte) 3);
                        wceVar2.R0(objO8);
                    }
                    wce wceVar6 = wceVar2;
                    q.H(z11, z15, (Function0) objO8, mbvVar4, o7lVarF10, z10, wceVar6, 12582918 | ((i13 >> 9) & SyslogConstants.LOG_ALERT) | (i13 & 3670016));
                    l7lVar = l7lVar;
                    i14 = i17;
                    pk5Var = pk5Var;
                    wceVar2 = wceVar6;
                    it = it5;
                    z14 = true;
                    i15 = i16;
                    sqwVar = sqwVar10;
                }
                wceVar = wceVar2;
                wceVar.w(false);
                wceVar.w(z14);
                zyuVar2 = zyuVarL;
                o7lVar3 = o7lVar2;
                z7 = z11;
                z8 = z10;
                z9 = z12;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                z7 = z;
                zyuVar2 = zyuVar;
                o7lVar3 = o7lVar2;
                z8 = z5;
                z9 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: mdv
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.N(tfgVar2, i2, function1, o7lVar3, z7, z9, z8, zyuVar2, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 3072;
        o7lVar2 = o7lVar;
        i6 = i5 | 24576;
        i7 = i4 & 32;
        if (i7 != 0) {
            if ((196608 & i3) == 0) {
                z4 = z2;
                if (wceVar2.i(z4)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i6 |= i8;
            }
            i9 = i4 & 64;
            if (i9 != 0) {
                if ((1572864 & i3) == 0) {
                    z5 = z3;
                    if (wceVar2.i(z5)) {
                        i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i10 = 524288;
                    }
                    i6 |= i10;
                }
                if ((12582912 & i3) == 0) {
                    i6 |= 4194304;
                }
                if ((4793491 & i6) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (wceVar2.t0(i6 & 1, z6)) {
                    wceVar2.y0();
                    i11 = i3 & 1;
                    l7lVar = l7l.b;
                    if (i11 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i7 != 0) {
                            z4 = false;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        zyuVarL = szr.L(wceVar2);
                        i12 = i6 & (-29360129);
                        z10 = z5;
                        z11 = true;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i7 != 0) {
                            z4 = false;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        zyuVarL = szr.L(wceVar2);
                        i12 = i6 & (-29360129);
                        z10 = z5;
                        z11 = true;
                    }
                    wceVar2.x();
                    objO0 = wceVar2.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = new sqw();
                        wceVar2.R0(objO0);
                    }
                    sqw sqwVar11 = (sqw) objO0;
                    j39 j39Var5 = (j39) wceVar2.n(lm5.h);
                    owt owtVar5 = qdv.a;
                    int iX4 = (int) j39Var5.x0(10.0f);
                    ndvVar = (ndv) sqwVar11.get(Integer.valueOf(i2));
                    if (ndvVar == null) {
                        ndvVar = ndv.c;
                    }
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = cn3.a(ndvVar.a);
                        wceVar2.R0(objO1);
                    }
                    hb1Var = (hb1) objO1;
                    z12 = z4;
                    objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = cn3.a(ndvVar.b);
                        wceVar2.R0(objO2);
                    }
                    hb1Var2 = (hb1) objO2;
                    objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = b.d(Boolean.FALSE, vlf.t);
                        wceVar2.R0(objO3);
                    }
                    uhlVar = (uhl) objO3;
                    zH = wceVar2.h(ndvVar) | wceVar2.j(hb1Var) | wceVar2.j(hb1Var2);
                    objO4 = wceVar2.o0();
                    if (zH) {
                        hb1Var3 = hb1Var2;
                        hb1Var4 = hb1Var;
                        objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                        wceVar2.R0(objO4);
                    } else {
                        hb1Var3 = hb1Var2;
                        hb1Var4 = hb1Var;
                        objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                        wceVar2.R0(objO4);
                    }
                    isg.k(wceVar2, ndvVar, (Function2) objO4);
                    fFloatValue = ((Number) hb1Var4.e()).floatValue();
                    fFloatValue2 = ((Number) hb1Var3.e()).floatValue();
                    if (z12) {
                        wceVar2.F0(2057909918);
                        mx8 mx8Var9 = zfx.a;
                        jD = py8.d.d(wceVar2);
                        z13 = false;
                        wceVar2.w(false);
                    } else {
                        z13 = false;
                        wceVar2.F0(2057992285);
                        mx8 mx8Var10 = zfx.a;
                        jD = vy8.d.d(wceVar2);
                        wceVar2.w(false);
                    }
                    long j9 = jD;
                    if (z10) {
                        wceVar2.F0(1313318759);
                        jD2 = c09.d.d(wceVar2);
                        wceVar2.w(z13);
                    } else if (z12) {
                        wceVar2.F0(1313321351);
                        jD2 = wy8.d.d(wceVar2);
                        wceVar2.w(z13);
                    } else {
                        wceVar2.F0(1313323719);
                        jD2 = py8.d.d(wceVar2);
                        wceVar2.w(z13);
                    }
                    j2 = jD2;
                    i13 = i12;
                    sqwVar = sqwVar11;
                    jD3 = py8.d.d(wceVar2);
                    d19 d19Var5 = d19.d;
                    i14 = iX4;
                    vz4Var = new vz4(d19Var5.d(wceVar2));
                    if (!zyuVarL.c()) {
                        vz4Var = null;
                    }
                    if (vz4Var != null) {
                        j3 = vz4Var.a;
                    } else {
                        j3 = jD3;
                    }
                    vz4Var2 = new vz4(d19Var5.d(wceVar2));
                    if (!zyuVarL.d()) {
                        vz4Var2 = null;
                    }
                    if (vz4Var2 != null) {
                        j4 = vz4Var2.a;
                    } else {
                        j4 = jD3;
                    }
                    rciVarC = ofj.C(new Pair[]{new Pair(Float.valueOf(0.0f), new vz4(j3)), new Pair(Float.valueOf(0.3f), new vz4(jD3)), new Pair(Float.valueOf(0.7f), new vz4(jD3)), new Pair(Float.valueOf(1.0f), new vz4(j4))});
                    j42 j42Var5 = new j42(4.0f, true, new b31((byte) 25));
                    o7l o7lVarU4 = ut3.u0(o7lVar2, czg.Min);
                    if (z11 != 0) {
                        o7lVarX = phw.e(l7lVar, 1.0f);
                    } else {
                        o7lVarX = phw.x(l7lVar, 3);
                    }
                    o7l o7lVarB4 = ln1.b0(yg8.n(yhv.c(o7lVarU4.d(o7lVarX), false, new gru((byte) 23)), j9, qdv.a), 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, 458751);
                    zH2 = wceVar2.h(rciVarC);
                    objO5 = wceVar2.o0();
                    if (zH2) {
                        objO5 = new kiu(rciVarC, HttpConstants.CR);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kiu(rciVarC, HttpConstants.CR);
                        wceVar2.R0(objO5);
                    }
                    o7l o7lVarF11 = ut3.F0(yg8.z(o7lVarB4, (Function1) objO5), 4.0f);
                    z14 = true;
                    o7l o7lVarQ5 = szr.Q(o7lVarF11, zyuVarL, true, false);
                    zG = wceVar2.g(j2) | wceVar2.e(fFloatValue) | wceVar2.e(fFloatValue2);
                    objO6 = wceVar2.o0();
                    if (zG) {
                        objO6 = new tt(j2, fFloatValue, fFloatValue2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new tt(j2, fFloatValue, fFloatValue2);
                        wceVar2.R0(objO6);
                    }
                    o7l o7lVarX6 = yg8.x(o7lVarQ5, (Function1) objO6);
                    idu iduVarA5 = hdu.a(j42Var5, jy9.l, wceVar2, 6);
                    int iHashCode5 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP5 = wceVar2.p();
                    o7l o7lVarF12 = e78.F(wceVar2, o7lVarX6);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA5, ik5.g);
                    h7z.f(wceVar2, q2qVarP5, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF12, ik5.d);
                    wceVar2.F0(464941130);
                    tfgVar2 = tfgVar;
                    it = tfgVar2.b.iterator();
                    i15 = 0;
                    while (it.hasNext()) {
                        next = it.next();
                        i16 = i15 + 1;
                        if (i15 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        mbv mbvVar5 = (mbv) next;
                        i17 = i14;
                        zF = wceVar2.f(i15) | wceVar2.f(i17);
                        objO7 = wceVar2.o0();
                        if (zF) {
                            sqwVar2 = sqwVar;
                            objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                            wceVar2.R0(objO7);
                        } else {
                            sqwVar2 = sqwVar;
                            objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                            wceVar2.R0(objO7);
                        }
                        o7l o7lVarF13 = eo1.F(l7lVar, (Function1) objO7);
                        sqw sqwVar12 = sqwVar2;
                        if (i15 == i2) {
                            z15 = z14;
                        } else {
                            z15 = false;
                        }
                        Iterator it6 = it;
                        if ((i13 & 896) == 256) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zF2 = z16 | wceVar2.f(i15);
                        objO8 = wceVar2.o0();
                        if (zF2) {
                            c2 = 3;
                            objO8 = new wth(function1, i15, (byte) 3);
                            wceVar2.R0(objO8);
                        } else {
                            c2 = 3;
                            objO8 = new wth(function1, i15, (byte) 3);
                            wceVar2.R0(objO8);
                        }
                        wce wceVar7 = wceVar2;
                        q.H(z11, z15, (Function0) objO8, mbvVar5, o7lVarF13, z10, wceVar7, 12582918 | ((i13 >> 9) & SyslogConstants.LOG_ALERT) | (i13 & 3670016));
                        l7lVar = l7lVar;
                        i14 = i17;
                        pk5Var = pk5Var;
                        wceVar2 = wceVar7;
                        it = it6;
                        z14 = true;
                        i15 = i16;
                        sqwVar = sqwVar12;
                    }
                    wceVar = wceVar2;
                    wceVar.w(false);
                    wceVar.w(z14);
                    zyuVar2 = zyuVarL;
                    o7lVar3 = o7lVar2;
                    z7 = z11;
                    z8 = z10;
                    z9 = z12;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    z7 = z;
                    zyuVar2 = zyuVar;
                    o7lVar3 = o7lVar2;
                    z8 = z5;
                    z9 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: mdv
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.N(tfgVar2, i2, function1, o7lVar3, z7, z9, z8, zyuVar2, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 1572864;
            z5 = z3;
            if ((12582912 & i3) == 0) {
                i6 |= 4194304;
            }
            if ((4793491 & i6) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (wceVar2.t0(i6 & 1, z6)) {
                wceVar2.y0();
                i11 = i3 & 1;
                l7lVar = l7l.b;
                if (i11 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i7 != 0) {
                        z4 = false;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    zyuVarL = szr.L(wceVar2);
                    i12 = i6 & (-29360129);
                    z10 = z5;
                    z11 = true;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i7 != 0) {
                        z4 = false;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    zyuVarL = szr.L(wceVar2);
                    i12 = i6 & (-29360129);
                    z10 = z5;
                    z11 = true;
                }
                wceVar2.x();
                objO0 = wceVar2.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new sqw();
                    wceVar2.R0(objO0);
                }
                sqw sqwVar13 = (sqw) objO0;
                j39 j39Var6 = (j39) wceVar2.n(lm5.h);
                owt owtVar6 = qdv.a;
                int iX5 = (int) j39Var6.x0(10.0f);
                ndvVar = (ndv) sqwVar13.get(Integer.valueOf(i2));
                if (ndvVar == null) {
                    ndvVar = ndv.c;
                }
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = cn3.a(ndvVar.a);
                    wceVar2.R0(objO1);
                }
                hb1Var = (hb1) objO1;
                z12 = z4;
                objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = cn3.a(ndvVar.b);
                    wceVar2.R0(objO2);
                }
                hb1Var2 = (hb1) objO2;
                objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    objO3 = b.d(Boolean.FALSE, vlf.t);
                    wceVar2.R0(objO3);
                }
                uhlVar = (uhl) objO3;
                zH = wceVar2.h(ndvVar) | wceVar2.j(hb1Var) | wceVar2.j(hb1Var2);
                objO4 = wceVar2.o0();
                if (zH) {
                    hb1Var3 = hb1Var2;
                    hb1Var4 = hb1Var;
                    objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                    wceVar2.R0(objO4);
                } else {
                    hb1Var3 = hb1Var2;
                    hb1Var4 = hb1Var;
                    objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                    wceVar2.R0(objO4);
                }
                isg.k(wceVar2, ndvVar, (Function2) objO4);
                fFloatValue = ((Number) hb1Var4.e()).floatValue();
                fFloatValue2 = ((Number) hb1Var3.e()).floatValue();
                if (z12) {
                    wceVar2.F0(2057909918);
                    mx8 mx8Var11 = zfx.a;
                    jD = py8.d.d(wceVar2);
                    z13 = false;
                    wceVar2.w(false);
                } else {
                    z13 = false;
                    wceVar2.F0(2057992285);
                    mx8 mx8Var12 = zfx.a;
                    jD = vy8.d.d(wceVar2);
                    wceVar2.w(false);
                }
                long j10 = jD;
                if (z10) {
                    wceVar2.F0(1313318759);
                    jD2 = c09.d.d(wceVar2);
                    wceVar2.w(z13);
                } else if (z12) {
                    wceVar2.F0(1313321351);
                    jD2 = wy8.d.d(wceVar2);
                    wceVar2.w(z13);
                } else {
                    wceVar2.F0(1313323719);
                    jD2 = py8.d.d(wceVar2);
                    wceVar2.w(z13);
                }
                j2 = jD2;
                i13 = i12;
                sqwVar = sqwVar13;
                jD3 = py8.d.d(wceVar2);
                d19 d19Var6 = d19.d;
                i14 = iX5;
                vz4Var = new vz4(d19Var6.d(wceVar2));
                if (!zyuVarL.c()) {
                    vz4Var = null;
                }
                if (vz4Var != null) {
                    j3 = vz4Var.a;
                } else {
                    j3 = jD3;
                }
                vz4Var2 = new vz4(d19Var6.d(wceVar2));
                if (!zyuVarL.d()) {
                    vz4Var2 = null;
                }
                if (vz4Var2 != null) {
                    j4 = vz4Var2.a;
                } else {
                    j4 = jD3;
                }
                rciVarC = ofj.C(new Pair[]{new Pair(Float.valueOf(0.0f), new vz4(j3)), new Pair(Float.valueOf(0.3f), new vz4(jD3)), new Pair(Float.valueOf(0.7f), new vz4(jD3)), new Pair(Float.valueOf(1.0f), new vz4(j4))});
                j42 j42Var6 = new j42(4.0f, true, new b31((byte) 25));
                o7l o7lVarU5 = ut3.u0(o7lVar2, czg.Min);
                if (z11 != 0) {
                    o7lVarX = phw.e(l7lVar, 1.0f);
                } else {
                    o7lVarX = phw.x(l7lVar, 3);
                }
                o7l o7lVarB5 = ln1.b0(yg8.n(yhv.c(o7lVarU5.d(o7lVarX), false, new gru((byte) 23)), j10, qdv.a), 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, 458751);
                zH2 = wceVar2.h(rciVarC);
                objO5 = wceVar2.o0();
                if (zH2) {
                    objO5 = new kiu(rciVarC, HttpConstants.CR);
                    wceVar2.R0(objO5);
                } else {
                    objO5 = new kiu(rciVarC, HttpConstants.CR);
                    wceVar2.R0(objO5);
                }
                o7l o7lVarF14 = ut3.F0(yg8.z(o7lVarB5, (Function1) objO5), 4.0f);
                z14 = true;
                o7l o7lVarQ6 = szr.Q(o7lVarF14, zyuVarL, true, false);
                zG = wceVar2.g(j2) | wceVar2.e(fFloatValue) | wceVar2.e(fFloatValue2);
                objO6 = wceVar2.o0();
                if (zG) {
                    objO6 = new tt(j2, fFloatValue, fFloatValue2);
                    wceVar2.R0(objO6);
                } else {
                    objO6 = new tt(j2, fFloatValue, fFloatValue2);
                    wceVar2.R0(objO6);
                }
                o7l o7lVarX7 = yg8.x(o7lVarQ6, (Function1) objO6);
                idu iduVarA6 = hdu.a(j42Var6, jy9.l, wceVar2, 6);
                int iHashCode6 = Long.hashCode(wceVar2.T);
                q2q q2qVarP6 = wceVar2.p();
                o7l o7lVarF15 = e78.F(wceVar2, o7lVarX7);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA6, ik5.g);
                h7z.f(wceVar2, q2qVarP6, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode6), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF15, ik5.d);
                wceVar2.F0(464941130);
                tfgVar2 = tfgVar;
                it = tfgVar2.b.iterator();
                i15 = 0;
                while (it.hasNext()) {
                    next = it.next();
                    i16 = i15 + 1;
                    if (i15 >= 0) {
                        iz4.p();
                        throw null;
                    }
                    mbv mbvVar6 = (mbv) next;
                    i17 = i14;
                    zF = wceVar2.f(i15) | wceVar2.f(i17);
                    objO7 = wceVar2.o0();
                    if (zF) {
                        sqwVar2 = sqwVar;
                        objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                        wceVar2.R0(objO7);
                    } else {
                        sqwVar2 = sqwVar;
                        objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                        wceVar2.R0(objO7);
                    }
                    o7l o7lVarF16 = eo1.F(l7lVar, (Function1) objO7);
                    sqw sqwVar14 = sqwVar2;
                    if (i15 == i2) {
                        z15 = z14;
                    } else {
                        z15 = false;
                    }
                    Iterator it7 = it;
                    if ((i13 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zF2 = z16 | wceVar2.f(i15);
                    objO8 = wceVar2.o0();
                    if (zF2) {
                        c2 = 3;
                        objO8 = new wth(function1, i15, (byte) 3);
                        wceVar2.R0(objO8);
                    } else {
                        c2 = 3;
                        objO8 = new wth(function1, i15, (byte) 3);
                        wceVar2.R0(objO8);
                    }
                    wce wceVar8 = wceVar2;
                    q.H(z11, z15, (Function0) objO8, mbvVar6, o7lVarF16, z10, wceVar8, 12582918 | ((i13 >> 9) & SyslogConstants.LOG_ALERT) | (i13 & 3670016));
                    l7lVar = l7lVar;
                    i14 = i17;
                    pk5Var = pk5Var;
                    wceVar2 = wceVar8;
                    it = it7;
                    z14 = true;
                    i15 = i16;
                    sqwVar = sqwVar14;
                }
                wceVar = wceVar2;
                wceVar.w(false);
                wceVar.w(z14);
                zyuVar2 = zyuVarL;
                o7lVar3 = o7lVar2;
                z7 = z11;
                z8 = z10;
                z9 = z12;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                z7 = z;
                zyuVar2 = zyuVar;
                o7lVar3 = o7lVar2;
                z8 = z5;
                z9 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: mdv
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.N(tfgVar2, i2, function1, o7lVar3, z7, z9, z8, zyuVar2, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i6 = 221184 | i5;
        z4 = z2;
        i9 = i4 & 64;
        if (i9 != 0) {
            if ((1572864 & i3) == 0) {
                z5 = z3;
                if (wceVar2.i(z5)) {
                    i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i10 = 524288;
                }
                i6 |= i10;
            }
            if ((12582912 & i3) == 0) {
                i6 |= 4194304;
            }
            if ((4793491 & i6) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (wceVar2.t0(i6 & 1, z6)) {
                wceVar2.y0();
                i11 = i3 & 1;
                l7lVar = l7l.b;
                if (i11 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i7 != 0) {
                        z4 = false;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    zyuVarL = szr.L(wceVar2);
                    i12 = i6 & (-29360129);
                    z10 = z5;
                    z11 = true;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i7 != 0) {
                        z4 = false;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    zyuVarL = szr.L(wceVar2);
                    i12 = i6 & (-29360129);
                    z10 = z5;
                    z11 = true;
                }
                wceVar2.x();
                objO0 = wceVar2.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new sqw();
                    wceVar2.R0(objO0);
                }
                sqw sqwVar15 = (sqw) objO0;
                j39 j39Var7 = (j39) wceVar2.n(lm5.h);
                owt owtVar7 = qdv.a;
                int iX6 = (int) j39Var7.x0(10.0f);
                ndvVar = (ndv) sqwVar15.get(Integer.valueOf(i2));
                if (ndvVar == null) {
                    ndvVar = ndv.c;
                }
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = cn3.a(ndvVar.a);
                    wceVar2.R0(objO1);
                }
                hb1Var = (hb1) objO1;
                z12 = z4;
                objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = cn3.a(ndvVar.b);
                    wceVar2.R0(objO2);
                }
                hb1Var2 = (hb1) objO2;
                objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    objO3 = b.d(Boolean.FALSE, vlf.t);
                    wceVar2.R0(objO3);
                }
                uhlVar = (uhl) objO3;
                zH = wceVar2.h(ndvVar) | wceVar2.j(hb1Var) | wceVar2.j(hb1Var2);
                objO4 = wceVar2.o0();
                if (zH) {
                    hb1Var3 = hb1Var2;
                    hb1Var4 = hb1Var;
                    objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                    wceVar2.R0(objO4);
                } else {
                    hb1Var3 = hb1Var2;
                    hb1Var4 = hb1Var;
                    objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                    wceVar2.R0(objO4);
                }
                isg.k(wceVar2, ndvVar, (Function2) objO4);
                fFloatValue = ((Number) hb1Var4.e()).floatValue();
                fFloatValue2 = ((Number) hb1Var3.e()).floatValue();
                if (z12) {
                    wceVar2.F0(2057909918);
                    mx8 mx8Var13 = zfx.a;
                    jD = py8.d.d(wceVar2);
                    z13 = false;
                    wceVar2.w(false);
                } else {
                    z13 = false;
                    wceVar2.F0(2057992285);
                    mx8 mx8Var14 = zfx.a;
                    jD = vy8.d.d(wceVar2);
                    wceVar2.w(false);
                }
                long j11 = jD;
                if (z10) {
                    wceVar2.F0(1313318759);
                    jD2 = c09.d.d(wceVar2);
                    wceVar2.w(z13);
                } else if (z12) {
                    wceVar2.F0(1313321351);
                    jD2 = wy8.d.d(wceVar2);
                    wceVar2.w(z13);
                } else {
                    wceVar2.F0(1313323719);
                    jD2 = py8.d.d(wceVar2);
                    wceVar2.w(z13);
                }
                j2 = jD2;
                i13 = i12;
                sqwVar = sqwVar15;
                jD3 = py8.d.d(wceVar2);
                d19 d19Var7 = d19.d;
                i14 = iX6;
                vz4Var = new vz4(d19Var7.d(wceVar2));
                if (!zyuVarL.c()) {
                    vz4Var = null;
                }
                if (vz4Var != null) {
                    j3 = vz4Var.a;
                } else {
                    j3 = jD3;
                }
                vz4Var2 = new vz4(d19Var7.d(wceVar2));
                if (!zyuVarL.d()) {
                    vz4Var2 = null;
                }
                if (vz4Var2 != null) {
                    j4 = vz4Var2.a;
                } else {
                    j4 = jD3;
                }
                rciVarC = ofj.C(new Pair[]{new Pair(Float.valueOf(0.0f), new vz4(j3)), new Pair(Float.valueOf(0.3f), new vz4(jD3)), new Pair(Float.valueOf(0.7f), new vz4(jD3)), new Pair(Float.valueOf(1.0f), new vz4(j4))});
                j42 j42Var7 = new j42(4.0f, true, new b31((byte) 25));
                o7l o7lVarU6 = ut3.u0(o7lVar2, czg.Min);
                if (z11 != 0) {
                    o7lVarX = phw.e(l7lVar, 1.0f);
                } else {
                    o7lVarX = phw.x(l7lVar, 3);
                }
                o7l o7lVarB6 = ln1.b0(yg8.n(yhv.c(o7lVarU6.d(o7lVarX), false, new gru((byte) 23)), j11, qdv.a), 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, 458751);
                zH2 = wceVar2.h(rciVarC);
                objO5 = wceVar2.o0();
                if (zH2) {
                    objO5 = new kiu(rciVarC, HttpConstants.CR);
                    wceVar2.R0(objO5);
                } else {
                    objO5 = new kiu(rciVarC, HttpConstants.CR);
                    wceVar2.R0(objO5);
                }
                o7l o7lVarF17 = ut3.F0(yg8.z(o7lVarB6, (Function1) objO5), 4.0f);
                z14 = true;
                o7l o7lVarQ7 = szr.Q(o7lVarF17, zyuVarL, true, false);
                zG = wceVar2.g(j2) | wceVar2.e(fFloatValue) | wceVar2.e(fFloatValue2);
                objO6 = wceVar2.o0();
                if (zG) {
                    objO6 = new tt(j2, fFloatValue, fFloatValue2);
                    wceVar2.R0(objO6);
                } else {
                    objO6 = new tt(j2, fFloatValue, fFloatValue2);
                    wceVar2.R0(objO6);
                }
                o7l o7lVarX8 = yg8.x(o7lVarQ7, (Function1) objO6);
                idu iduVarA7 = hdu.a(j42Var7, jy9.l, wceVar2, 6);
                int iHashCode7 = Long.hashCode(wceVar2.T);
                q2q q2qVarP7 = wceVar2.p();
                o7l o7lVarF18 = e78.F(wceVar2, o7lVarX8);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA7, ik5.g);
                h7z.f(wceVar2, q2qVarP7, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode7), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF18, ik5.d);
                wceVar2.F0(464941130);
                tfgVar2 = tfgVar;
                it = tfgVar2.b.iterator();
                i15 = 0;
                while (it.hasNext()) {
                    next = it.next();
                    i16 = i15 + 1;
                    if (i15 >= 0) {
                        iz4.p();
                        throw null;
                    }
                    mbv mbvVar7 = (mbv) next;
                    i17 = i14;
                    zF = wceVar2.f(i15) | wceVar2.f(i17);
                    objO7 = wceVar2.o0();
                    if (zF) {
                        sqwVar2 = sqwVar;
                        objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                        wceVar2.R0(objO7);
                    } else {
                        sqwVar2 = sqwVar;
                        objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                        wceVar2.R0(objO7);
                    }
                    o7l o7lVarF19 = eo1.F(l7lVar, (Function1) objO7);
                    sqw sqwVar16 = sqwVar2;
                    if (i15 == i2) {
                        z15 = z14;
                    } else {
                        z15 = false;
                    }
                    Iterator it8 = it;
                    if ((i13 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zF2 = z16 | wceVar2.f(i15);
                    objO8 = wceVar2.o0();
                    if (zF2) {
                        c2 = 3;
                        objO8 = new wth(function1, i15, (byte) 3);
                        wceVar2.R0(objO8);
                    } else {
                        c2 = 3;
                        objO8 = new wth(function1, i15, (byte) 3);
                        wceVar2.R0(objO8);
                    }
                    wce wceVar9 = wceVar2;
                    q.H(z11, z15, (Function0) objO8, mbvVar7, o7lVarF19, z10, wceVar9, 12582918 | ((i13 >> 9) & SyslogConstants.LOG_ALERT) | (i13 & 3670016));
                    l7lVar = l7lVar;
                    i14 = i17;
                    pk5Var = pk5Var;
                    wceVar2 = wceVar9;
                    it = it8;
                    z14 = true;
                    i15 = i16;
                    sqwVar = sqwVar16;
                }
                wceVar = wceVar2;
                wceVar.w(false);
                wceVar.w(z14);
                zyuVar2 = zyuVarL;
                o7lVar3 = o7lVar2;
                z7 = z11;
                z8 = z10;
                z9 = z12;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                z7 = z;
                zyuVar2 = zyuVar;
                o7lVar3 = o7lVar2;
                z8 = z5;
                z9 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: mdv
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.N(tfgVar2, i2, function1, o7lVar3, z7, z9, z8, zyuVar2, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 1572864;
        z5 = z3;
        if ((12582912 & i3) == 0) {
            i6 |= 4194304;
        }
        if ((4793491 & i6) != 4793490) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (wceVar2.t0(i6 & 1, z6)) {
            wceVar2.y0();
            i11 = i3 & 1;
            l7lVar = l7l.b;
            if (i11 != 0) {
                if (i18 != 0) {
                    o7lVar2 = l7lVar;
                }
                if (i7 != 0) {
                    z4 = false;
                }
                if (i9 != 0) {
                    z5 = false;
                }
                zyuVarL = szr.L(wceVar2);
                i12 = i6 & (-29360129);
                z10 = z5;
                z11 = true;
            } else {
                if (i18 != 0) {
                    o7lVar2 = l7lVar;
                }
                if (i7 != 0) {
                    z4 = false;
                }
                if (i9 != 0) {
                    z5 = false;
                }
                zyuVarL = szr.L(wceVar2);
                i12 = i6 & (-29360129);
                z10 = z5;
                z11 = true;
            }
            wceVar2.x();
            objO0 = wceVar2.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new sqw();
                wceVar2.R0(objO0);
            }
            sqw sqwVar17 = (sqw) objO0;
            j39 j39Var8 = (j39) wceVar2.n(lm5.h);
            owt owtVar8 = qdv.a;
            int iX7 = (int) j39Var8.x0(10.0f);
            ndvVar = (ndv) sqwVar17.get(Integer.valueOf(i2));
            if (ndvVar == null) {
                ndvVar = ndv.c;
            }
            objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = cn3.a(ndvVar.a);
                wceVar2.R0(objO1);
            }
            hb1Var = (hb1) objO1;
            z12 = z4;
            objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = cn3.a(ndvVar.b);
                wceVar2.R0(objO2);
            }
            hb1Var2 = (hb1) objO2;
            objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO3);
            }
            uhlVar = (uhl) objO3;
            zH = wceVar2.h(ndvVar) | wceVar2.j(hb1Var) | wceVar2.j(hb1Var2);
            objO4 = wceVar2.o0();
            if (zH) {
                hb1Var3 = hb1Var2;
                hb1Var4 = hb1Var;
                objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                wceVar2.R0(objO4);
            } else {
                hb1Var3 = hb1Var2;
                hb1Var4 = hb1Var;
                objO4 = new zz0((Object) ndvVar, (Object) hb1Var4, (Object) hb1Var3, (Object) uhlVar, (Continuation) null, (byte) 20);
                wceVar2.R0(objO4);
            }
            isg.k(wceVar2, ndvVar, (Function2) objO4);
            fFloatValue = ((Number) hb1Var4.e()).floatValue();
            fFloatValue2 = ((Number) hb1Var3.e()).floatValue();
            if (z12) {
                wceVar2.F0(2057909918);
                mx8 mx8Var15 = zfx.a;
                jD = py8.d.d(wceVar2);
                z13 = false;
                wceVar2.w(false);
            } else {
                z13 = false;
                wceVar2.F0(2057992285);
                mx8 mx8Var16 = zfx.a;
                jD = vy8.d.d(wceVar2);
                wceVar2.w(false);
            }
            long j12 = jD;
            if (z10) {
                wceVar2.F0(1313318759);
                jD2 = c09.d.d(wceVar2);
                wceVar2.w(z13);
            } else if (z12) {
                wceVar2.F0(1313321351);
                jD2 = wy8.d.d(wceVar2);
                wceVar2.w(z13);
            } else {
                wceVar2.F0(1313323719);
                jD2 = py8.d.d(wceVar2);
                wceVar2.w(z13);
            }
            j2 = jD2;
            i13 = i12;
            sqwVar = sqwVar17;
            jD3 = py8.d.d(wceVar2);
            d19 d19Var8 = d19.d;
            i14 = iX7;
            vz4Var = new vz4(d19Var8.d(wceVar2));
            if (!zyuVarL.c()) {
                vz4Var = null;
            }
            if (vz4Var != null) {
                j3 = vz4Var.a;
            } else {
                j3 = jD3;
            }
            vz4Var2 = new vz4(d19Var8.d(wceVar2));
            if (!zyuVarL.d()) {
                vz4Var2 = null;
            }
            if (vz4Var2 != null) {
                j4 = vz4Var2.a;
            } else {
                j4 = jD3;
            }
            rciVarC = ofj.C(new Pair[]{new Pair(Float.valueOf(0.0f), new vz4(j3)), new Pair(Float.valueOf(0.3f), new vz4(jD3)), new Pair(Float.valueOf(0.7f), new vz4(jD3)), new Pair(Float.valueOf(1.0f), new vz4(j4))});
            j42 j42Var8 = new j42(4.0f, true, new b31((byte) 25));
            o7l o7lVarU7 = ut3.u0(o7lVar2, czg.Min);
            if (z11 != 0) {
                o7lVarX = phw.e(l7lVar, 1.0f);
            } else {
                o7lVarX = phw.x(l7lVar, 3);
            }
            o7l o7lVarB7 = ln1.b0(yg8.n(yhv.c(o7lVarU7.d(o7lVarX), false, new gru((byte) 23)), j12, qdv.a), 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, 458751);
            zH2 = wceVar2.h(rciVarC);
            objO5 = wceVar2.o0();
            if (zH2) {
                objO5 = new kiu(rciVarC, HttpConstants.CR);
                wceVar2.R0(objO5);
            } else {
                objO5 = new kiu(rciVarC, HttpConstants.CR);
                wceVar2.R0(objO5);
            }
            o7l o7lVarF110 = ut3.F0(yg8.z(o7lVarB7, (Function1) objO5), 4.0f);
            z14 = true;
            o7l o7lVarQ8 = szr.Q(o7lVarF110, zyuVarL, true, false);
            zG = wceVar2.g(j2) | wceVar2.e(fFloatValue) | wceVar2.e(fFloatValue2);
            objO6 = wceVar2.o0();
            if (zG) {
                objO6 = new tt(j2, fFloatValue, fFloatValue2);
                wceVar2.R0(objO6);
            } else {
                objO6 = new tt(j2, fFloatValue, fFloatValue2);
                wceVar2.R0(objO6);
            }
            o7l o7lVarX9 = yg8.x(o7lVarQ8, (Function1) objO6);
            idu iduVarA8 = hdu.a(j42Var8, jy9.l, wceVar2, 6);
            int iHashCode8 = Long.hashCode(wceVar2.T);
            q2q q2qVarP8 = wceVar2.p();
            o7l o7lVarF111 = e78.F(wceVar2, o7lVarX9);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA8, ik5.g);
            h7z.f(wceVar2, q2qVarP8, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode8), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF111, ik5.d);
            wceVar2.F0(464941130);
            tfgVar2 = tfgVar;
            it = tfgVar2.b.iterator();
            i15 = 0;
            while (it.hasNext()) {
                next = it.next();
                i16 = i15 + 1;
                if (i15 >= 0) {
                    iz4.p();
                    throw null;
                }
                mbv mbvVar8 = (mbv) next;
                i17 = i14;
                zF = wceVar2.f(i15) | wceVar2.f(i17);
                objO7 = wceVar2.o0();
                if (zF) {
                    sqwVar2 = sqwVar;
                    objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                    wceVar2.R0(objO7);
                } else {
                    sqwVar2 = sqwVar;
                    objO7 = new ec3(sqwVar2, i15, i17, (byte) 5);
                    wceVar2.R0(objO7);
                }
                o7l o7lVarF112 = eo1.F(l7lVar, (Function1) objO7);
                sqw sqwVar18 = sqwVar2;
                if (i15 == i2) {
                    z15 = z14;
                } else {
                    z15 = false;
                }
                Iterator it9 = it;
                if ((i13 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                zF2 = z16 | wceVar2.f(i15);
                objO8 = wceVar2.o0();
                if (zF2) {
                    c2 = 3;
                    objO8 = new wth(function1, i15, (byte) 3);
                    wceVar2.R0(objO8);
                } else {
                    c2 = 3;
                    objO8 = new wth(function1, i15, (byte) 3);
                    wceVar2.R0(objO8);
                }
                wce wceVar10 = wceVar2;
                q.H(z11, z15, (Function0) objO8, mbvVar8, o7lVarF112, z10, wceVar10, 12582918 | ((i13 >> 9) & SyslogConstants.LOG_ALERT) | (i13 & 3670016));
                l7lVar = l7lVar;
                i14 = i17;
                pk5Var = pk5Var;
                wceVar2 = wceVar10;
                it = it9;
                z14 = true;
                i15 = i16;
                sqwVar = sqwVar18;
            }
            wceVar = wceVar2;
            wceVar.w(false);
            wceVar.w(z14);
            zyuVar2 = zyuVarL;
            o7lVar3 = o7lVar2;
            z7 = z11;
            z8 = z10;
            z9 = z12;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            z7 = z;
            zyuVar2 = zyuVar;
            o7lVar3 = o7lVar2;
            z8 = z5;
            z9 = z4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: mdv
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.N(tfgVar2, i2, function1, o7lVar3, z7, z9, z8, zyuVar2, (rk5) obj, p45.i0(i3 | 1), i4);
                    return Unit.a;
                }
            };
        }
    }

    public boolean O(TextView textView) {
        int i2;
        if (!qp6.a.contains(this)) {
            try {
                String strReplace = new Regex("\\s").replace(nk20.j(textView), "");
                int length = strReplace.length();
                if (length >= 12 && length <= 19) {
                    int i3 = length - 1;
                    if (i3 >= 0) {
                        boolean z = false;
                        i2 = 0;
                        while (true) {
                            int i4 = i3 - 1;
                            char cCharAt = strReplace.charAt(i3);
                            if (Character.isDigit(cCharAt)) {
                                int iDigit = Character.digit((int) cCharAt, 10);
                                if (iDigit < 0) {
                                    throw new IllegalArgumentException("Char " + cCharAt + " is not a decimal digit");
                                }
                                if (z && (iDigit = iDigit * 2) > 9) {
                                    iDigit = (iDigit % 10) + 1;
                                }
                                i2 += iDigit;
                                z = !z;
                                if (i4 < 0) {
                                    break;
                                }
                                i3 = i4;
                            }
                        }
                    } else {
                        i2 = 0;
                    }
                    if (i2 % 10 == 0) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                qp6.a(this, th);
                return false;
            }
        }
        return false;
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) {
        ((pbt) obj).close();
        return Unit.a;
    }

    public boolean R(a aVar) {
        String str = aVar.p;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // defpackage.tr3
    public byte[] a(byte[] bArr, int i2, int i3) {
        return Arrays.copyOfRange(bArr, i2, i3 + i2);
    }

    @Override // defpackage.bal
    public ka30 b() {
        S();
        throw null;
    }

    @Override // defpackage.jhr
    public float c(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += ((n720) it.next()).f.h;
        }
        return i2;
    }

    @Override // defpackage.bal
    public ijc d() {
        S();
        throw null;
    }

    @Override // defpackage.bal
    public n640 e() {
        S();
        throw null;
    }

    @Override // defpackage.bal
    public long f() {
        S();
        throw null;
    }

    @Override // defpackage.bal
    public zkg g() {
        S();
        throw null;
    }

    @Override // defpackage.bal
    public qua h() {
        S();
        throw null;
    }

    @Override // defpackage.bal
    public g620 i() {
        S();
        throw null;
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        Object objC = lxcVar.c(new ftr(ze3.class, Executor.class));
        objC.getClass();
        return oo3.J((Executor) objC);
    }

    @Override // defpackage.bal
    public skd k() {
        S();
        throw null;
    }

    @Override // defpackage.bal
    public ov9 l() {
        S();
        throw null;
    }

    @Override // defpackage.bal
    public a9o m() {
        S();
        throw null;
    }

    @Override // defpackage.bal
    public itp n() {
        S();
        throw null;
    }

    @Override // defpackage.bal
    public xs5 o() {
        S();
        throw null;
    }

    @Override // defpackage.bal
    public gw7 p() {
        S();
        throw null;
    }

    @Override // defpackage.bal
    public ary q() {
        S();
        throw null;
    }

    @Override // defpackage.bal
    public gw7 r() {
        S();
        throw null;
    }

    @Override // defpackage.kax
    public l91 s(va0 va0Var) {
        jt5 jt5Var = va0Var.a;
        SharedPreferences sharedPreferences = jt5Var.b.getSharedPreferences("amplitude-identify-intercept-" + jt5Var.e, 0);
        String str = jt5Var.e;
        zgj zgjVarT = jt5Var.g.t(va0Var);
        sharedPreferences.getClass();
        return new l91(str, zgjVarT, sharedPreferences, new File(jt5Var.a(), "identify-intercept"), va0Var.m, new v51(va0Var, (byte) 1));
    }

    @Override // defpackage.bal
    public y0v t() {
        S();
        throw null;
    }

    @Override // defpackage.jhr
    public cpy u(float f2) {
        vu9 vu9Var = wu9.c;
        o1g o1gVarC = e8x.c(bb20.G0((int) f2, cv9.SECONDS));
        return dpy.e(R.string.time_hours_minutes_label, dpy.f(o1gVarC.a), dpy.f(o1gVarC.b));
    }

    @Override // defpackage.nup
    public Object v(ict ictVar) {
        return ((v150) ictVar).c;
    }

    public void w(Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2) {
        wce wceVar;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1043689262);
        int i3 = (wceVar2.j(function0) ? 4 : 2) | i2 | (wceVar2.j(function1) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function2) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar = wceVar2;
            ss4.i.a(new bpy(R.string.park_download_dialog_cancel_downloaded_park_title), new tb60(new bpy(R.string.park_download_dialog_cancel_downloaded_park_cancel_button), function0), new tb60(new bpy(R.string.park_download_dialog_cancel_downloaded_park_confirm_button), function1), null, null, new bpy(R.string.park_download_dialog_cancel_downloaded_park_description), null, function2, null, null, wceVar, (i3 << 15) & 29360128, 6, 856);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1((Object) this, (Object) function0, (Object) function1, (Object) function2, i2, (byte) 7);
        }
    }

    @Override // defpackage.saa
    public void x(waa waaVar) {
        int i2;
        String str = waaVar.a;
        int i3 = waaVar.d;
        int length = str.length();
        if (i3 < length) {
            char cCharAt = str.charAt(i3);
            i2 = 0;
            while (u8o.G(cCharAt) && i3 < length) {
                i2++;
                i3++;
                if (i3 < length) {
                    cCharAt = str.charAt(i3);
                }
            }
        } else {
            i2 = 0;
        }
        if (i2 >= 2) {
            char cCharAt2 = str.charAt(waaVar.d);
            char cCharAt3 = str.charAt(waaVar.d + 1);
            if (u8o.G(cCharAt2) && u8o.G(cCharAt3)) {
                waaVar.d((char) ((cCharAt3 - '0') + ((cCharAt2 - '0') * 10) + 130));
                waaVar.d += 2;
                return;
            } else {
                throw new IllegalArgumentException("not digits: " + cCharAt2 + cCharAt3);
            }
        }
        char cA = waaVar.a();
        int iK = u8o.K(waaVar.d, 0, str);
        if (iK == 0) {
            if (!u8o.H(cA)) {
                waaVar.d((char) (cA + 1));
                waaVar.d++;
                return;
            } else {
                waaVar.d((char) 235);
                waaVar.d((char) (cA - 127));
                waaVar.d++;
                return;
            }
        }
        if (iK == 1) {
            waaVar.d((char) 230);
            waaVar.e = 1;
            return;
        }
        if (iK == 2) {
            waaVar.d((char) 239);
            waaVar.e = 2;
            return;
        }
        if (iK == 3) {
            waaVar.d((char) 238);
            waaVar.e = 3;
        } else if (iK == 4) {
            waaVar.d((char) 240);
            waaVar.e = 4;
        } else if (iK != 5) {
            k530.f("Illegal mode: ".concat(String.valueOf(iK)));
        } else {
            waaVar.d((char) 231);
            waaVar.e = 5;
        }
    }

    public void y(Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(528955480);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ss4.i.a(new bpy(R.string.delete_waypoint_dialog_title), new tb60(new bpy(R.string.delete), function0), new tb60(new bpy(R.string.keep), function1), null, null, new bpy(R.string.delete_waypoint_dialog_description), null, function2, null, null, wceVar, (i3 << 15) & 29360128, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cmz(this, function0, function1, function2, i2, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0138  */
    /* JADX WARN: Code duplicated, block: B:103:0x0196  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00db  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x0106  */
    /* JADX WARN: Code duplicated, block: B:89:0x0108  */
    /* JADX WARN: Code duplicated, block: B:92:0x0113 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0115  */
    /* JADX WARN: Code duplicated, block: B:96:0x0128  */
    /* JADX WARN: Code duplicated, block: B:99:0x0136 A[ADDED_TO_REGION] */
    public void z(pr4 pr4Var, pr4 pr4Var2, int i2, Function1 function1, o7l o7lVar, Function1 function2, rk5 rk5Var, int i3, int i4) {
        int i5;
        pr4 pr4Var3;
        int i6;
        o7l o7lVar2;
        int i7;
        Function1 function3;
        int i8;
        boolean z;
        wce wceVar;
        Function1 function4;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        pk5 pk5Var;
        Function1 function5;
        boolean z2;
        Object objO0;
        uhl uhlVar;
        boolean z3;
        boolean z4;
        Object objO1;
        byte b2;
        boolean zH;
        Object objO2;
        Object objO3;
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1413089743);
        if ((i3 & 6) == 0) {
            i5 = (wceVar2.h(pr4Var) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            pr4Var3 = pr4Var2;
            i5 |= wceVar2.h(pr4Var3) ? 32 : 16;
        } else {
            pr4Var3 = pr4Var2;
        }
        if ((i3 & 384) == 0) {
            i6 = i2;
            i5 |= wceVar2.f(i6) ? 256 : 128;
        } else {
            i6 = i2;
        }
        if ((i3 & 3072) == 0) {
            i5 |= wceVar2.i(true) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        int i9 = i4 & 32;
        if (i9 == 0) {
            if ((196608 & i3) == 0) {
                o7lVar2 = o7lVar;
                i5 |= wceVar2.h(o7lVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i7 = i4 & 64;
            if (i7 != 0) {
                if ((1572864 & i3) == 0) {
                    function3 = function2;
                    if (wceVar2.j(function3)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i5 |= i8;
                }
                if ((599187 & i5) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i5 & 1, z)) {
                    if (i9 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i7 != 0) {
                        objO3 = wceVar2.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qhv((byte) 26);
                            wceVar2.R0(objO3);
                        }
                        function5 = (Function1) objO3;
                    } else {
                        function5 = function3;
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO0 = wceVar2.o0();
                    if (z2 || objO0 == pk5Var) {
                        objO0 = b.d(pr4Var, vlf.t);
                        wceVar2.R0(objO0);
                    }
                    uhlVar = (uhl) objO0;
                    pr4 pr4Var4 = (pr4) uhlVar.getValue();
                    boolean zH2 = wceVar2.h(uhlVar);
                    if ((3670016 & i5) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | zH2;
                    objO1 = wceVar2.o0();
                    b2 = 10;
                    if (z4 || objO1 == pk5Var) {
                        objO1 = new ou(function5, uhlVar, b2);
                        wceVar2.R0(objO1);
                    }
                    Function1 function6 = (Function1) objO1;
                    zH = ((i5 & 57344) == 16384) | wceVar2.h(uhlVar);
                    objO2 = wceVar2.o0();
                    if (zH || objO2 == pk5Var) {
                        objO2 = new bq5(function1, uhlVar, b2);
                        wceVar2.R0(objO2);
                    }
                    Function0 function0 = (Function0) objO2;
                    mx8 mx8Var = zfx.a;
                    long jD = e19.d.d(wceVar2);
                    c09 c09Var = c09.d;
                    long jD2 = c09Var.d(wceVar2);
                    hz8 hz8Var = hz8.d;
                    long jD3 = hz8Var.d(wceVar2);
                    long jD4 = c09Var.d(wceVar2);
                    long jD5 = hz8Var.d(wceVar2);
                    Function1 function7 = function5;
                    qq8 qq8VarO = lwi.O(jD, jD2, jD3, jD4, jD5, wceVar2, 818);
                    wceVar = wceVar2;
                    int i10 = ((i5 >> 9) & 896) | (i5 & 7168);
                    int i11 = i5 << 9;
                    o7lVar2 = o7lVar4;
                    rjw.b(pr4Var4, function6, o7lVar2, pr4Var3, i6, function0, qq8VarO, wceVar, i10 | (i11 & 57344) | (i11 & 458752), 0);
                    function4 = function7;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    function4 = function3;
                }
                o7lVar3 = o7lVar2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new riw(this, pr4Var, pr4Var2, i2, function1, o7lVar3, function4, i3, i4);
                }
            }
            i5 |= 1572864;
            function3 = function2;
            if ((599187 & i5) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i5 & 1, z)) {
                if (i9 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i7 != 0) {
                    objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qhv((byte) 26);
                        wceVar2.R0(objO3);
                    }
                    function5 = (Function1) objO3;
                } else {
                    function5 = function3;
                }
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO0 = wceVar2.o0();
                if (z2) {
                    objO0 = b.d(pr4Var, vlf.t);
                    wceVar2.R0(objO0);
                } else {
                    objO0 = b.d(pr4Var, vlf.t);
                    wceVar2.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                pr4 pr4Var5 = (pr4) uhlVar.getValue();
                boolean zH3 = wceVar2.h(uhlVar);
                if ((3670016 & i5) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | zH3;
                objO1 = wceVar2.o0();
                b2 = 10;
                if (z4) {
                    objO1 = new ou(function5, uhlVar, b2);
                    wceVar2.R0(objO1);
                } else {
                    objO1 = new ou(function5, uhlVar, b2);
                    wceVar2.R0(objO1);
                }
                Function1 function8 = (Function1) objO1;
                zH = ((i5 & 57344) == 16384) | wceVar2.h(uhlVar);
                objO2 = wceVar2.o0();
                if (zH) {
                    objO2 = new bq5(function1, uhlVar, b2);
                    wceVar2.R0(objO2);
                } else {
                    objO2 = new bq5(function1, uhlVar, b2);
                    wceVar2.R0(objO2);
                }
                Function0 function9 = (Function0) objO2;
                mx8 mx8Var2 = zfx.a;
                long jD6 = e19.d.d(wceVar2);
                c09 c09Var2 = c09.d;
                long jD7 = c09Var2.d(wceVar2);
                hz8 hz8Var2 = hz8.d;
                long jD8 = hz8Var2.d(wceVar2);
                long jD9 = c09Var2.d(wceVar2);
                long jD10 = hz8Var2.d(wceVar2);
                Function1 function10 = function5;
                qq8 qq8VarO2 = lwi.O(jD6, jD7, jD8, jD9, jD10, wceVar2, 818);
                wceVar = wceVar2;
                int i12 = ((i5 >> 9) & 896) | (i5 & 7168);
                int i13 = i5 << 9;
                o7lVar2 = o7lVar4;
                rjw.b(pr4Var5, function8, o7lVar2, pr4Var3, i6, function9, qq8VarO2, wceVar, i12 | (i13 & 57344) | (i13 & 458752), 0);
                function4 = function10;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                function4 = function3;
            }
            o7lVar3 = o7lVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new riw(this, pr4Var, pr4Var2, i2, function1, o7lVar3, function4, i3, i4);
            }
        }
        i5 |= 196608;
        o7lVar2 = o7lVar;
        i7 = i4 & 64;
        if (i7 != 0) {
            if ((1572864 & i3) == 0) {
                function3 = function2;
                if (wceVar2.j(function3)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i5 |= i8;
            }
            if ((599187 & i5) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i5 & 1, z)) {
                if (i9 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i7 != 0) {
                    objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qhv((byte) 26);
                        wceVar2.R0(objO3);
                    }
                    function5 = (Function1) objO3;
                } else {
                    function5 = function3;
                }
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO0 = wceVar2.o0();
                if (z2) {
                    objO0 = b.d(pr4Var, vlf.t);
                    wceVar2.R0(objO0);
                } else {
                    objO0 = b.d(pr4Var, vlf.t);
                    wceVar2.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                pr4 pr4Var6 = (pr4) uhlVar.getValue();
                boolean zH4 = wceVar2.h(uhlVar);
                if ((3670016 & i5) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | zH4;
                objO1 = wceVar2.o0();
                b2 = 10;
                if (z4) {
                    objO1 = new ou(function5, uhlVar, b2);
                    wceVar2.R0(objO1);
                } else {
                    objO1 = new ou(function5, uhlVar, b2);
                    wceVar2.R0(objO1);
                }
                Function1 function11 = (Function1) objO1;
                zH = ((i5 & 57344) == 16384) | wceVar2.h(uhlVar);
                objO2 = wceVar2.o0();
                if (zH) {
                    objO2 = new bq5(function1, uhlVar, b2);
                    wceVar2.R0(objO2);
                } else {
                    objO2 = new bq5(function1, uhlVar, b2);
                    wceVar2.R0(objO2);
                }
                Function0 function12 = (Function0) objO2;
                mx8 mx8Var3 = zfx.a;
                long jD11 = e19.d.d(wceVar2);
                c09 c09Var3 = c09.d;
                long jD12 = c09Var3.d(wceVar2);
                hz8 hz8Var3 = hz8.d;
                long jD13 = hz8Var3.d(wceVar2);
                long jD14 = c09Var3.d(wceVar2);
                long jD15 = hz8Var3.d(wceVar2);
                Function1 function13 = function5;
                qq8 qq8VarO3 = lwi.O(jD11, jD12, jD13, jD14, jD15, wceVar2, 818);
                wceVar = wceVar2;
                int i14 = ((i5 >> 9) & 896) | (i5 & 7168);
                int i15 = i5 << 9;
                o7lVar2 = o7lVar4;
                rjw.b(pr4Var6, function11, o7lVar2, pr4Var3, i6, function12, qq8VarO3, wceVar, i14 | (i15 & 57344) | (i15 & 458752), 0);
                function4 = function13;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                function4 = function3;
            }
            o7lVar3 = o7lVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new riw(this, pr4Var, pr4Var2, i2, function1, o7lVar3, function4, i3, i4);
            }
        }
        i5 |= 1572864;
        function3 = function2;
        if ((599187 & i5) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i5 & 1, z)) {
            if (i9 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            pk5Var = qk5.a;
            if (i7 != 0) {
                objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    objO3 = new qhv((byte) 26);
                    wceVar2.R0(objO3);
                }
                function5 = (Function1) objO3;
            } else {
                function5 = function3;
            }
            if ((i5 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO0 = wceVar2.o0();
            if (z2) {
                objO0 = b.d(pr4Var, vlf.t);
                wceVar2.R0(objO0);
            } else {
                objO0 = b.d(pr4Var, vlf.t);
                wceVar2.R0(objO0);
            }
            uhlVar = (uhl) objO0;
            pr4 pr4Var7 = (pr4) uhlVar.getValue();
            boolean zH5 = wceVar2.h(uhlVar);
            if ((3670016 & i5) == 1048576) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | zH5;
            objO1 = wceVar2.o0();
            b2 = 10;
            if (z4) {
                objO1 = new ou(function5, uhlVar, b2);
                wceVar2.R0(objO1);
            } else {
                objO1 = new ou(function5, uhlVar, b2);
                wceVar2.R0(objO1);
            }
            Function1 function14 = (Function1) objO1;
            zH = ((i5 & 57344) == 16384) | wceVar2.h(uhlVar);
            objO2 = wceVar2.o0();
            if (zH) {
                objO2 = new bq5(function1, uhlVar, b2);
                wceVar2.R0(objO2);
            } else {
                objO2 = new bq5(function1, uhlVar, b2);
                wceVar2.R0(objO2);
            }
            Function0 function15 = (Function0) objO2;
            mx8 mx8Var4 = zfx.a;
            long jD16 = e19.d.d(wceVar2);
            c09 c09Var4 = c09.d;
            long jD17 = c09Var4.d(wceVar2);
            hz8 hz8Var4 = hz8.d;
            long jD18 = hz8Var4.d(wceVar2);
            long jD19 = c09Var4.d(wceVar2);
            long jD110 = hz8Var4.d(wceVar2);
            Function1 function16 = function5;
            qq8 qq8VarO4 = lwi.O(jD16, jD17, jD18, jD19, jD110, wceVar2, 818);
            wceVar = wceVar2;
            int i16 = ((i5 >> 9) & 896) | (i5 & 7168);
            int i17 = i5 << 9;
            o7lVar2 = o7lVar4;
            rjw.b(pr4Var7, function14, o7lVar2, pr4Var3, i6, function15, qq8VarO4, wceVar, i16 | (i17 & 57344) | (i17 & 458752), 0);
            function4 = function16;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            function4 = function3;
        }
        o7lVar3 = o7lVar2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new riw(this, pr4Var, pr4Var2, i2, function1, o7lVar3, function4, i3, i4);
        }
    }
}
