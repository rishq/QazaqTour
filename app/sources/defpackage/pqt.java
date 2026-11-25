package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pqt extends vb3 {
    public final npc e;
    public final mnc f;
    public w7f g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pqt(npc npcVar, mnc mncVar, long j) {
        super(j);
        mncVar.getClass();
        this.e = npcVar;
        this.f = mncVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        String str;
        wnc wncVar = (wnc) dj20Var;
        wncVar.getClass();
        xnc xncVar = (xnc) wncVar;
        xncVar.B = this.e;
        synchronized (xncVar) {
            xncVar.F |= 1;
        }
        xncVar.m(21);
        xncVar.p();
        xncVar.C = this;
        synchronized (xncVar) {
            xncVar.F |= 2;
        }
        xncVar.m(7);
        xncVar.p();
        ConstraintLayout constraintLayout = wncVar.t;
        constraintLayout.setPaddingRelative(constraintLayout.getPaddingStart(), wncVar.t.getPaddingTop(), wncVar.t.getPaddingEnd(), this.e.h);
        TextView textView = wncVar.u;
        final Object[] objArr = 0 == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: nqt
            public final /* synthetic */ pqt c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b = objArr;
                pqt pqtVar = this.c;
                switch (b) {
                    case 0:
                        tnc tncVar = pqtVar.f.a;
                        npc npcVar = pqtVar.e;
                        tncVar.getClass();
                        tncVar.c.a(npc.a(npcVar, null, null, true, 223));
                        break;
                    default:
                        pqtVar.f.a.b(pqtVar.e);
                        break;
                }
            }
        });
        final byte b = 1;
        wncVar.y.setOnClickListener(new View.OnClickListener(this) { // from class: nqt
            public final /* synthetic */ pqt c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                pqt pqtVar = this.c;
                switch (b2) {
                    case 0:
                        tnc tncVar = pqtVar.f.a;
                        npc npcVar = pqtVar.e;
                        tncVar.getClass();
                        tncVar.c.a(npc.a(npcVar, null, null, true, 223));
                        break;
                    default:
                        pqtVar.f.a.b(pqtVar.e);
                        break;
                }
            }
        });
        npc npcVar = this.e;
        int i2 = oqt.a[npcVar.f.ordinal()];
        if (i2 == 1) {
            str = npcVar.c;
        } else if (i2 != 2) {
            k530.a();
            return;
        } else {
            qyi qyiVar = npcVar.e;
            str = ((qyiVar instanceof kyi) && npcVar.f == b610.DisplayTranslatedText) ? ((hq00) ((kyi) qyiVar).a).a : npcVar.c;
        }
        wncVar.s.setText(str);
        w7f w7fVar = new w7f();
        this.g = w7fVar;
        wncVar.w.setAdapter(w7fVar);
        boolean z = this.e.e instanceof nyi;
        w7f w7fVar2 = this.g;
        if (!z) {
            if (w7fVar2 != null) {
                w7fVar2.k(y9a.b, true);
                return;
            } else {
                Intrinsics.l("adapter");
                throw null;
            }
        }
        if (w7fVar2 == null) {
            Intrinsics.l("adapter");
            throw null;
        }
        int lineCount = wncVar.s.getLineCount();
        ArrayList arrayList = new ArrayList(lineCount);
        for (int i3 = 0; i3 < lineCount; i3++) {
            arrayList.add(new qqt(i3, this.f.a()));
        }
        w7fVar2.k(arrayList, true);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_review_text_item;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        pqt pqtVar = ub3Var instanceof pqt ? (pqt) ub3Var : null;
        return Intrinsics.f(pqtVar != null ? pqtVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = wnc.D;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        wnc wncVar = (wnc) ek20.c(null, view, R.layout.feed_review_text_item);
        s7j.U(wncVar, this.f.a());
        return wncVar;
    }
}
