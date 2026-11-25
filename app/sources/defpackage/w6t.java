package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import com.bumptech.glide.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w6t extends h63 {
    public w6t A;
    public boolean B = true;
    public boolean C;
    public boolean D;
    public final Context s;
    public final m7t t;
    public final Class u;
    public final e0f v;
    public yp00 w;
    public Object x;
    public ArrayList y;
    public w6t z;

    static {
    }

    public w6t(a aVar, m7t m7tVar, Class cls, Context context) {
        q7t q7tVar;
        this.t = m7tVar;
        this.u = cls;
        this.s = context;
        j52 j52Var = m7tVar.b.e.e;
        yp00 yp00Var = (yp00) j52Var.get(cls);
        if (yp00Var == null) {
            for (Map.Entry entry : (c52) j52Var.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    yp00Var = (yp00) entry.getValue();
                }
            }
        }
        this.w = yp00Var == null ? e0f.i : yp00Var;
        this.v = aVar.e;
        Iterator it = m7tVar.j.iterator();
        while (it.hasNext()) {
            t((k7t) it.next());
        }
        synchronized (m7tVar) {
            q7tVar = m7tVar.k;
        }
        a(q7tVar);
    }

    public final w6t A(String str) {
        return B(str);
    }

    public final w6t B(Object obj) {
        if (this.p) {
            return clone().B(obj);
        }
        this.x = obj;
        this.C = true;
        l();
        return this;
    }

    public final g7t C() {
        g7t g7tVar = new g7t();
        x(g7tVar, g7tVar, this, yqk.m);
        return g7tVar;
    }

    public final w6t D(w6t w6tVar) {
        if (this.p) {
            return clone().D(w6tVar);
        }
        this.z = w6tVar;
        l();
        return this;
    }

    public final w6t E(ls9 ls9Var) {
        if (this.p) {
            return clone().E(ls9Var);
        }
        this.w = ls9Var;
        this.B = false;
        l();
        return this;
    }

    @Override // defpackage.h63
    public final boolean equals(Object obj) {
        if (!(obj instanceof w6t)) {
            return false;
        }
        w6t w6tVar = (w6t) obj;
        return super.equals(w6tVar) && Objects.equals(this.u, w6tVar.u) && this.w.equals(w6tVar.w) && Objects.equals(this.x, w6tVar.x) && Objects.equals(this.y, w6tVar.y) && Objects.equals(this.z, w6tVar.z) && Objects.equals(this.A, w6tVar.A) && this.B == w6tVar.B && this.C == w6tVar.C;
    }

    @Override // defpackage.h63
    public final int hashCode() {
        return ta20.O(this.C ? 1 : 0, ta20.O(this.B ? 1 : 0, ta20.P(ta20.P(ta20.P(ta20.P(ta20.P(ta20.P(ta20.P(super.hashCode(), this.u), this.w), this.x), this.y), this.z), this.A), null)));
    }

    public final w6t t(k7t k7tVar) {
        if (this.p) {
            return clone().t(k7tVar);
        }
        if (k7tVar != null) {
            ArrayList arrayList = this.y;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.y = arrayList;
            }
            arrayList.add(k7tVar);
        }
        l();
        return this;
    }

    @Override // defpackage.h63
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final w6t a(h63 h63Var) {
        mcj.H(h63Var);
        return (w6t) super.a(h63Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public final o6t v(Object obj, ydy ydyVar, k7t k7tVar, a7t a7tVar, yp00 yp00Var, o5r o5rVar, int i, int i2, h63 h63Var, Executor executor) {
        a7t a7tVar2;
        a7t auaVar;
        h63 h63Var2;
        o6t tfwVar;
        o5r o5rVar2;
        if (this.A != null) {
            auaVar = new aua(obj, a7tVar);
            a7tVar2 = auaVar;
        } else {
            a7tVar2 = null;
            auaVar = a7tVar;
        }
        w6t w6tVar = this.z;
        if (w6tVar == null) {
            Context context = this.s;
            e0f e0fVar = this.v;
            h63Var2 = h63Var;
            tfwVar = new tfw(context, e0fVar, obj, this.x, this.u, h63Var2, i, i2, o5rVar, ydyVar, k7tVar, this.y, auaVar, e0fVar.f, yp00Var.b, executor);
        } else {
            if (this.D) {
                k530.f("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
                return null;
            }
            yp00 yp00Var2 = w6tVar.B ? yp00Var : w6tVar.w;
            if (h63.f(w6tVar.b, 8)) {
                o5rVar2 = this.z.d;
            } else {
                int i3 = u6t.b[o5rVar.ordinal()];
                if (i3 == 1) {
                    o5rVar2 = o5r.NORMAL;
                } else if (i3 == 2) {
                    o5rVar2 = o5r.HIGH;
                } else {
                    if (i3 != 3 && i3 != 4) {
                        k530.i(this.d, "unknown priority: ");
                        return null;
                    }
                    o5rVar2 = o5r.IMMEDIATE;
                }
            }
            o5r o5rVar3 = o5rVar2;
            w6t w6tVar2 = this.z;
            int i4 = w6tVar2.i;
            int i5 = w6tVar2.h;
            if (ta20.T(i, i2)) {
                w6t w6tVar3 = this.z;
                if (!ta20.T(w6tVar3.i, w6tVar3.h)) {
                    i4 = h63Var.i;
                    i5 = h63Var.h;
                }
            }
            int i6 = i5;
            int i7 = i4;
            hsy hsyVar = new hsy(obj, auaVar);
            Context context2 = this.s;
            e0f e0fVar2 = this.v;
            tfw tfwVar2 = new tfw(context2, e0fVar2, obj, this.x, this.u, h63Var, i, i2, o5rVar, ydyVar, k7tVar, this.y, hsyVar, e0fVar2.f, yp00Var.b, executor);
            this.D = true;
            w6t w6tVar4 = this.z;
            o6t o6tVarV = w6tVar4.v(obj, ydyVar, k7tVar, hsyVar, yp00Var2, o5rVar3, i7, i6, w6tVar4, executor);
            this.D = false;
            hsyVar.c = tfwVar2;
            hsyVar.d = o6tVarV;
            h63Var2 = h63Var;
            tfwVar = hsyVar;
        }
        if (a7tVar2 == null) {
            return tfwVar;
        }
        w6t w6tVar5 = this.A;
        int i8 = w6tVar5.i;
        int i9 = w6tVar5.h;
        if (ta20.T(i, i2)) {
            w6t w6tVar6 = this.A;
            if (!ta20.T(w6tVar6.i, w6tVar6.h)) {
                i8 = h63Var2.i;
                i9 = h63Var2.h;
            }
        }
        w6t w6tVar7 = this.A;
        aua auaVar2 = a7tVar2;
        o6t o6tVarV2 = w6tVar7.v(obj, ydyVar, k7tVar, auaVar2, w6tVar7.w, w6tVar7.d, i8, i9, w6tVar7, executor);
        auaVar2.c = tfwVar;
        auaVar2.d = o6tVarV2;
        return auaVar2;
    }

    @Override // defpackage.h63
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final w6t clone() {
        w6t w6tVar = (w6t) super.clone();
        w6tVar.w = w6tVar.w.clone();
        if (w6tVar.y != null) {
            w6tVar.y = new ArrayList(w6tVar.y);
        }
        w6t w6tVar2 = w6tVar.z;
        if (w6tVar2 != null) {
            w6tVar.z = w6tVar2.clone();
        }
        w6t w6tVar3 = w6tVar.A;
        if (w6tVar3 != null) {
            w6tVar.A = w6tVar3.clone();
        }
        return w6tVar;
    }

    public final void x(ydy ydyVar, g7t g7tVar, h63 h63Var, Executor executor) {
        mcj.H(ydyVar);
        if (!this.C) {
            k530.l("You must call #load() before calling #into()");
            return;
        }
        o6t o6tVarV = v(new Object(), ydyVar, g7tVar, null, this.w, h63Var.d, h63Var.i, h63Var.h, h63Var, executor);
        o6t request = ydyVar.getRequest();
        if (o6tVarV.e(request) && (h63Var.g || !request.b())) {
            mcj.I(request, "Argument must not be null");
            if (request.isRunning()) {
                return;
            }
            request.j();
            return;
        }
        this.t.j(ydyVar);
        ydyVar.h(o6tVarV);
        m7t m7tVar = this.t;
        synchronized (m7tVar) {
            m7tVar.g.b.add(ydyVar);
            wgw wgwVar = m7tVar.e;
            ((Set) wgwVar.d).add(o6tVarV);
            if (wgwVar.c) {
                o6tVarV.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    Log.v("RequestTracker", "Paused, delaying request");
                }
                ((HashSet) wgwVar.e).add(o6tVarV);
            } else {
                o6tVarV.j();
            }
        }
    }

    public final void y(ImageView imageView) {
        h63 h63VarG;
        ydy tc3Var;
        ta20.w();
        mcj.H(imageView);
        if (!h63.f(this.b, 2048) && imageView.getScaleType() != null) {
            switch (u6t.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    h63VarG = clone().g(ap9.d, new nc4());
                    break;
                case 2:
                    h63VarG = clone().k(ap9.c, new oc4(), false);
                    break;
                case 3:
                case 4:
                case 5:
                    h63VarG = clone().k(ap9.b, new d5d(), false);
                    break;
                case 6:
                    h63VarG = clone().k(ap9.c, new oc4(), false);
                    break;
                default:
                    h63VarG = this;
                    break;
            }
        } else {
            h63VarG = this;
        }
        sx5 sx5Var = this.v.c;
        Class cls = this.u;
        if (Bitmap.class.equals(cls)) {
            tc3Var = new tc3(imageView, (byte) 0);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                i1f.w("Unhandled class: ", cls, ", try .as*(Class).transcode(ResourceTranscoder)");
                return;
            }
            tc3Var = new tc3(imageView, (byte) 1);
        }
        x(tc3Var, null, h63VarG, yqk.l);
    }

    public final w6t z(k7t k7tVar) {
        if (this.p) {
            return clone().z(k7tVar);
        }
        this.y = null;
        return t(k7tVar);
    }
}
