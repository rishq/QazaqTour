package defpackage;

import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a800 extends lwx implements y3e {
    public /* synthetic */ w700 h;
    public /* synthetic */ boolean i;
    public final /* synthetic */ xs4 j;
    public final /* synthetic */ long k;
    public final /* synthetic */ float l;
    public final /* synthetic */ int m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a800(xs4 xs4Var, long j, float f, int i, boolean z, boolean z2, Continuation continuation) {
        super(3, continuation);
        this.j = xs4Var;
        this.k = j;
        this.l = f;
        this.m = i;
        this.n = z;
        this.o = z2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean z = this.n;
        boolean z2 = this.o;
        a800 a800Var = new a800(this.j, this.k, this.l, this.m, z, z2, (Continuation) obj3);
        a800Var.h = (w700) obj;
        a800Var.i = zBooleanValue;
        return a800Var.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        long j;
        w700 w700Var = this.h;
        boolean z = this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ((c800) this.j.f).getClass();
        w700Var.getClass();
        ArrayList arrayList = new ArrayList();
        rae raeVar = rae.c;
        long j2 = this.k;
        if (this.n) {
            arrayList.add(new ibe(new bpy(R.string.gallery_segment_control_latest), "latest_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "Latest", new d8e(j2), raeVar, null, false, 96));
        } else {
            if (w700Var.d) {
                arrayList.add(new ibe(new bpy(R.string.gallery_segment_control_latest), "latest_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "Latest", new d8e(j2), raeVar, null, false, 96));
            }
            if (w700Var.b) {
                j = j2;
                arrayList.add(new ibe(new bpy(R.string.gallery_segment_control_sights), "sights_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "Sights", new d8e(j2), wae.c, null, z, 32));
            } else {
                j = j2;
            }
            if (w700Var.c) {
                arrayList.add(new ibe(new bpy(R.string.gallery_segment_control_seasons), "seasons_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "Seasons", new d8e(j), vae.c, null, z, 32));
            }
            if (w700Var.a) {
                arrayList.add(new jbe(new bpy(R.string.gallery_segment_control_tour), j, this.l, this.m));
            }
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            kbe kbeVar = (kbe) it.next();
            boolean z2 = kbeVar instanceof jbe;
            boolean z3 = (kbeVar instanceof ibe) && (((ibe) kbeVar).e instanceof rae);
            if (!this.o) {
                z2 = z2 || z3;
            }
            if (z2) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (i == -1) {
            numValueOf = null;
        }
        return new b800(numValueOf != null ? numValueOf.intValue() : 0, isg.c0(arrayList));
    }
}
