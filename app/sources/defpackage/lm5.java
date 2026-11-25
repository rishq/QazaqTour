package defpackage;

import androidx.compose.ui.node.Owner;
import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class lm5 {
    public static final bx9 a = new bx9(p41.s, (byte) 1);
    public static final bx9 b = new bx9(p41.t, (byte) 1);
    public static final bx9 c = new bx9(p41.u, (byte) 1);
    public static final bx9 d = new bx9(qp.o, (byte) 1);
    public static final bx9 e = new bx9(p41.v, (byte) 1);
    public static final bx9 f = new bx9(qp.p, (byte) 1);
    public static final bx9 g = new bx9(qp.r, (byte) 1);
    public static final bx9 h = new bx9(p41.w, (byte) 1);
    public static final bx9 i = new bx9(p41.x, (byte) 1);
    public static final bx9 j = new bx9(p41.z, (byte) 1);
    public static final bx9 k = new bx9(p41.y, (byte) 1);
    public static final bx9 l = new bx9(p41.A, (byte) 1);
    public static final bx9 m = new bx9(p41.B, (byte) 1);
    public static final bx9 n = new bx9(p41.C, (byte) 1);
    public static final bx9 o = new bx9(qp.s, (byte) 1);
    public static final bx9 p;
    public static final bx9 q;
    public static final bx9 r;
    public static final bx9 s;
    public static final bx9 t;
    public static final bx9 u;
    public static final bx9 v;
    public static final bx9 w;
    public static final bx9 x;

    static {
        myh.b(new nj5((byte) 2));
        p = new bx9(p41.F, (byte) 1);
        q = new bx9(p41.E, (byte) 1);
        r = new bx9(p41.G, (byte) 1);
        s = new bx9(p41.H, (byte) 1);
        t = new bx9(p41.I, (byte) 1);
        u = new bx9(p41.J, (byte) 1);
        v = new bx9(p41.D, (byte) 1);
        w = new bx9(qp.t, (byte) 0);
        x = new bx9(qp.q, (byte) 1);
    }

    public static final void a(Owner owner, ea1 ea1Var, gh5 gh5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1925803616);
        int i3 = (wceVar.h(owner) ? 4 : 2) | i2 | (wceVar.h(ea1Var) ? 32 : 16) | (wceVar.j(gh5Var) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            a41 a41Var = (a41) owner;
            cor corVarA = a.a(a41Var.m4getAccessibilityManager());
            cor corVarA2 = b.a(a41Var.getAutofill());
            cor corVarA3 = d.a(a41Var.getAutofillManager());
            cor corVarA4 = c.a(a41Var.getAutofillTree());
            cor corVarA5 = e.a(a41Var.m6getClipboardManager());
            cor corVarA6 = f.a(a41Var.m5getClipboard());
            cor corVarA7 = h.a(a41Var.getDensity());
            cor corVarA8 = i.a(a41Var.getFocusOwner());
            cor corVarA9 = j.a(a41Var.getFontLoader());
            corVarA9.f = false;
            cor corVarA10 = k.a(a41Var.getFontFamilyResolver());
            corVarA10.f = false;
            isg.c(new cor[]{corVarA, corVarA2, corVarA3, corVarA4, corVarA5, corVarA6, corVarA7, corVarA8, corVarA9, corVarA10, l.a(a41Var.getHapticFeedBack()), m.a(a41Var.getInputModeManager()), n.a(a41Var.getLayoutDirection()), p.a(a41Var.getTextInputService()), q.a(a41Var.getSoftwareKeyboardController()), r.a(a41Var.getTextToolbar()), s.a(ea1Var), t.a(a41Var.getViewConfiguration()), u.a(a41Var.getWindowInfo()), v.a(a41Var.getPointerIconService()), g.a(a41Var.getGraphicsContext()), h6j.a().a(a41Var.getRetainedValuesStore()), o.a(a41Var.getLocaleList())}, gh5Var, wceVar, ((i3 >> 3) & SyslogConstants.LOG_ALERT) | 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new km5(owner, ea1Var, gh5Var, i2);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
