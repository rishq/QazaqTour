package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliLinkPrimaryMedium;
import com.alltrails.tagcloud.TagCloud;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i520 extends h520 implements o4o {
    public static final c9j L;
    public static final SparseIntArray M;
    public final q4o I;
    public final q4o J;
    public long K;

    static {
        c9j c9jVar = new c9j(15);
        L = c9jVar;
        c9jVar.w(0, new int[]{6, 7}, new int[]{R.layout.include_review_comment_default, R.layout.include_review_comment_first_review}, new String[]{"include_review_comment_default", "include_review_comment_first_review"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.topDivider, 8);
        sparseIntArray.put(R.id.thumbnailCardView, 9);
        sparseIntArray.put(R.id.subjectThumbnail, 10);
        sparseIntArray.put(R.id.reviewMenu, 11);
        sparseIntArray.put(R.id.ratingTimestampTopBarrier, 12);
        sparseIntArray.put(R.id.ratingBar, 13);
        sparseIntArray.put(R.id.ratingTimestampBottomBarrier, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i520(View view) {
        Object[] objArrL = ek20.l(view, 15, L, M);
        TagCloud tagCloud = (TagCloud) objArrL[3];
        zhg zhgVar = (zhg) objArrL[6];
        aig aigVar = (aig) objArrL[7];
        DenaliLinkPrimaryMedium denaliLinkPrimaryMedium = (DenaliLinkPrimaryMedium) objArrL[4];
        ComposeView composeView = (ComposeView) objArrL[13];
        super(null, view, tagCloud, zhgVar, aigVar, denaliLinkPrimaryMedium, composeView, (ConstraintLayout) objArrL[0], (ImageView) objArrL[11], (ComposeView) objArrL[10], (CardView) objArrL[9], (TextView) objArrL[2], (View) objArrL[8], (DenaliLinkPrimaryMedium) objArrL[1], (ImageView) objArrL[5]);
        this.K = -1L;
        this.s.setTag(null);
        zhg zhgVar2 = this.t;
        if (zhgVar2 != null) {
            zhgVar2.i = this;
        }
        aig aigVar2 = this.u;
        if (aigVar2 != null) {
            aigVar2.i = this;
        }
        this.v.setTag(null);
        this.x.setTag(null);
        this.B.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new q4o(this, 2, (byte) 0);
        this.J = new q4o(this, 1, (byte) 0);
        j();
    }

    @Override // defpackage.o4o
    public final void a(int i) {
        if (i == 1) {
            emt emtVar = this.F;
            skt sktVar = this.G;
            if (sktVar == null || emtVar == null) {
                return;
            }
            sktVar.w2(emtVar.a.f);
            return;
        }
        if (i != 2) {
            return;
        }
        emt emtVar2 = this.F;
        skt sktVar2 = this.G;
        if (sktVar2 == null || emtVar2 == null) {
            return;
        }
        sktVar2.E4(emtVar2.a.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.widget.ImageView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [int] */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        int i;
        int i2;
        boolean z;
        String str;
        List<h6y> list;
        String str2;
        String str3;
        ?? r8;
        TagCloud tagCloud;
        zhg zhgVar;
        aig aigVar;
        int i3;
        upt uptVar;
        vkt vktVar;
        synchronized (this) {
            j = this.K;
            this.K = 0L;
        }
        emt emtVar = this.F;
        long j2 = 20 & j;
        int i4 = 0;
        if (j2 != 0) {
            if (emtVar != null) {
                i3 = emtVar.v;
                list = emtVar.g;
                str2 = emtVar.f;
                uptVar = emtVar.k;
                str3 = emtVar.i;
                i2 = emtVar.w;
                vktVar = emtVar.n;
            } else {
                i3 = 0;
                i2 = 0;
                list = null;
                str2 = null;
                uptVar = null;
                str3 = null;
                vktVar = null;
            }
            String name = uptVar != null ? uptVar.getName() : null;
            if (vktVar != null) {
                int i5 = vktVar.l;
                i = vktVar.j;
                z = vktVar.e;
                String str4 = name;
                r8 = i5;
                i4 = i3;
                str = str4;
            } else {
                i = 0;
                z = false;
                i4 = i3;
                str = name;
            }
            if (j2 != 0) {
                tagCloud = this.s;
                tagCloud.getClass();
                if (list != null) {
                    tagCloud.setTags(list);
                }
                this.s.setVisibility(i4);
                zhgVar = this.t;
                zhgVar.u = emtVar;
                synchronized (zhgVar) {
                    zhgVar.x |= 1;
                }
                zhgVar.m(57);
                zhgVar.p();
                aigVar = this.u;
                aigVar.u = emtVar;
                synchronized (aigVar) {
                    aigVar.x |= 1;
                }
                aigVar.m(57);
                aigVar.p();
                x9j.a0(this.v, str3);
                this.v.setVisibility(i2);
                x9j.a0(this.B, str2);
                x9j.a0(this.D, str);
                this.E.setVisibility(i);
                ?? r0 = this.E;
                r0.getClass();
                r0.setImageResource(r8);
                f6j.Z(this.E, this.I, z);
            }
            if ((j & 16) != 0) {
                this.v.setOnClickListener(this.J);
            }
            this.t.e();
            this.u.e();
        }
        i = 0;
        i2 = 0;
        z = false;
        str = null;
        list = null;
        str2 = null;
        str3 = null;
        r8 = z;
        if (j2 != 0) {
            tagCloud = this.s;
            tagCloud.getClass();
            if (list != null) {
                tagCloud.setTags(list);
            }
            this.s.setVisibility(i4);
            zhgVar = this.t;
            zhgVar.u = emtVar;
            synchronized (zhgVar) {
                zhgVar.x |= 1;
                zhgVar.m(57);
                zhgVar.p();
                aigVar = this.u;
                aigVar.u = emtVar;
                synchronized (aigVar) {
                    aigVar.x |= 1;
                    aigVar.m(57);
                    aigVar.p();
                    x9j.a0(this.v, str3);
                    this.v.setVisibility(i2);
                    x9j.a0(this.B, str2);
                    x9j.a0(this.D, str);
                    this.E.setVisibility(i);
                    ?? r1 = this.E;
                    r1.getClass();
                    r1.setImageResource(r8);
                    f6j.Z(this.E, this.I, z);
                }
            }
        }
        if ((j & 16) != 0) {
            this.v.setOnClickListener(this.J);
        }
        this.t.e();
        this.u.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.K != 0) {
                    return true;
                }
                return this.t.h() || this.u.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.K = 16L;
        }
        this.t.j();
        this.u.j();
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.K |= 1;
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 2;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.t.s(l8iVar);
        this.u.s(l8iVar);
    }
}
