package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.magicimagepager.MagicImagePager;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements ho8 {
    public final /* synthetic */ byte b;
    public final Object c;

    public d(d03 d03Var) {
        this.b = (byte) 1;
        d03Var.getClass();
        this.c = d03Var;
    }

    @Override // defpackage.ho8
    public final void onStart(l8i l8iVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ect ectVar = gct.c;
                ((d74) obj).resumeWith(Unit.a);
                return;
            case 1:
                l8iVar.getClass();
                ((d03) obj).c();
                return;
            default:
                l8iVar.getClass();
                MagicImagePager magicImagePager = (MagicImagePager) obj;
                RecyclerView imagePager = magicImagePager.getImagePager();
                mks mksVar = magicImagePager.j;
                if (mksVar != null) {
                    c5q.K(l8iVar, mksVar, imagePager);
                    return;
                } else {
                    Intrinsics.l("scrollListener");
                    throw null;
                }
        }
    }

    public /* synthetic */ d(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
