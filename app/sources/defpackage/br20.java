package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class br20 extends c {
    public static final i9n e = new i9n((byte) 11);
    public final t72 b;
    public final /* synthetic */ byte c;
    public final Object d;

    public br20(zvz zvzVar) {
        ExecutorService executorServiceNewFixedThreadPool;
        iei ieiVar = new iei(this);
        xi50 xi50Var = new xi50((Object) this, (byte) 3);
        synchronized (u84.a) {
            try {
                executorServiceNewFixedThreadPool = u84.b;
                if (executorServiceNewFixedThreadPool == null) {
                    executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
                    u84.b = executorServiceNewFixedThreadPool;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        t72 t72Var = new t72(xi50Var, new i550((Object) executorServiceNewFixedThreadPool, (Object) zvzVar, (byte) 6));
        this.b = t72Var;
        t72Var.d.add(ieiVar);
    }

    public final void a(ArrayList arrayList) {
        t72 t72Var = this.b;
        xi50 xi50Var = t72Var.a;
        int i = t72Var.g + 1;
        t72Var.g = i;
        ArrayList arrayList2 = t72Var.e;
        if (arrayList == arrayList2) {
            return;
        }
        if (arrayList2 != null) {
            ((Executor) t72Var.b.c).execute(new s72(t72Var, arrayList2, arrayList, i, (byte) 0));
            return;
        }
        t72Var.e = arrayList;
        t72Var.f = Collections.unmodifiableList(arrayList);
        xi50Var.l(0, arrayList.size());
        t72Var.a();
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.b.f.size();
    }

    @Override // androidx.recyclerview.widget.c
    public int getItemViewType(int i) {
        switch (this.c) {
            case 1:
                ((pmt) this.b.f.get(i)).getClass();
                return 101;
            default:
                return super.getItemViewType(i);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        byte b = 3;
        switch (this.c) {
            case 0:
                ar20 ar20Var = (ar20) hVar;
                ar20Var.getClass();
                us20 us20Var = (us20) this.b.f.get(i);
                sek sekVar = ar20Var.a;
                sekVar.s((l8i) this.d);
                tek tekVar = (tek) sekVar;
                tekVar.z = us20Var;
                synchronized (tekVar) {
                    tekVar.C |= 2048;
                    break;
                }
                tekVar.m(3);
                tekVar.p();
                sekVar.v.setOnClickListener(new wn8(this, us20Var));
                return;
            default:
                ymt ymtVar = (ymt) hVar;
                ymtVar.getClass();
                if (ymtVar instanceof xmt) {
                    Object obj = this.b.f.get(i);
                    obj.getClass();
                    ((xmt) ymtVar).a.setContent(new gh5(true, -769456975, new e4w((pmt) obj, this, b)));
                }
                if (ymtVar instanceof wmt) {
                    ((wmt) ymtVar).a.setContent(uwm.f);
                    return;
                }
                return;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                viewGroup.getClass();
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                int i2 = sek.A;
                sek sekVar = (sek) z68.c(layoutInflaterFrom, R.layout.map_waypoint_list_item, viewGroup, false);
                sekVar.getClass();
                return new ar20(sekVar);
            default:
                viewGroup.getClass();
                if (i == 101) {
                    Context context = viewGroup.getContext();
                    context.getClass();
                    return new xmt(new ComposeView(context, null, 6));
                }
                Context context2 = viewGroup.getContext();
                context2.getClass();
                return new wmt(new ComposeView(context2, null, 6));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public br20(p3s p3sVar) {
        this(i9n.l);
        this.c = (byte) 1;
        this.d = p3sVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public br20(l8i l8iVar) {
        this(e);
        this.c = (byte) 0;
        l8iVar.getClass();
        this.d = l8iVar;
    }
}
