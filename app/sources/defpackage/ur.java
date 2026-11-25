package defpackage;

import android.view.Menu;
import android.view.View;
import android.widget.PopupMenu;
import com.alltrails.alltrails.R;
import com.alltrails.bannertoolbar.BannerToolbar;
import com.alltrails.bannertoolbar.BannerToolbarItemCard;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ur implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ur(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Integer num;
        byte b = this.b;
        byte b2 = 1;
        int i = this.c;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                ycq ycqVar = (ycq) obj4;
                ks ksVar = (ks) obj3;
                jdq jdqVar = (jdq) obj2;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                float fIntValue = (ycqVar.equals(xcq.a) || (num = (Integer) ksVar.h().get(ycqVar.a)) == null) ? i : num.intValue();
                float fL = ksVar.l();
                if (fL <= fIntValue) {
                    fIntValue = fL;
                }
                int i2 = jdqVar.c;
                int i3 = i - i2;
                if (i3 < 0) {
                    i3 = 0;
                }
                idqVar.h(jdqVar, 0, ixr.d(gmk.b((i - fIntValue) - i2), 0, i3), 0.0f);
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj4;
                ook ookVar = (ook) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                idq idqVar2 = (idq) obj;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    List list = (List) arrayList.get(i4);
                    int size2 = list.size();
                    int[] iArr = new int[size2];
                    int i5 = 0;
                    while (i5 < size2) {
                        iArr[i5] = ((jdq) list.get(i5)).b + (i5 < list.size() - 1 ? ookVar.N(8.0f) : 0);
                        i5++;
                    }
                    int[] iArr2 = new int[size2];
                    int i6 = 0;
                    for (int i7 = 0; i7 < size2; i7++) {
                        i6 += iArr[i7];
                    }
                    int i8 = i - i6;
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < size2) {
                        int i11 = iArr[i9];
                        iArr2[i10] = i8;
                        i8 += i11;
                        i9++;
                        i10++;
                    }
                    int size3 = list.size();
                    for (int i12 = 0; i12 < size3; i12++) {
                        idqVar2.h((jdq) list.get(i12), iArr2[i12], ((Number) arrayList2.get(i4)).intValue(), 0.0f);
                    }
                }
                break;
            case 2:
                BannerToolbar bannerToolbar = (BannerToolbar) obj4;
                int i13 = BannerToolbar.h;
                ((View) obj).getClass();
                PopupMenu popupMenu = new PopupMenu(bannerToolbar.getContext(), (BannerToolbarItemCard) bannerToolbar.b.e, 0, R.attr.actionOverflowMenuStyle, 0);
                popupMenu.getMenuInflater().inflate(i, popupMenu.getMenu());
                Menu menu = popupMenu.getMenu();
                menu.getClass();
                ((lu10) obj3).invoke(menu);
                popupMenu.setOnMenuItemClickListener((kpd) obj2);
                popupMenu.setOnDismissListener(new o03(bannerToolbar, (byte) 0));
                Function0 function0 = bannerToolbar.f;
                if (function0 != null) {
                    function0.invoke();
                }
                popupMenu.show();
                break;
            case 3:
                kaf kafVar = (kaf) obj;
                kafVar.getClass();
                ((Function1) obj4).invoke(new zaf(0L, kaf.a(kafVar, ((p9f) obj3).a.toAnalyticsValue(), Integer.valueOf(i), ((i9f) obj2).b, 24)));
                break;
            case 4:
                String str = (String) obj4;
                String str2 = (String) obj3;
                ibo iboVar = (ibo) obj2;
                bih bihVar = (bih) obj;
                bihVar.getClass();
                if (str != null && str2 != null) {
                    bihVar.putString(str, str2);
                }
                bihVar.W0(iboVar.getKey(), Integer.valueOf(i));
                break;
            case 5:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                tfg tfgVar = ((lkp) obj4).b;
                m0iVar.f(tfgVar.b.size(), null, new sk(tfgVar, (byte) 29), new gh5(true, 2039820996, new mel(tfgVar, (yi7) obj3, i, b2)));
                m0i.e(m0iVar, null, null, new gh5(true, 804058509, new kn((Function0) obj2, (byte) 18)), 3);
                break;
            default:
                List list2 = (List) obj4;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0iVar2.f(list2.size(), new gmu(new gl00((byte) 9), list2, (byte) 9), new dlp(list2, (byte) 17), new gh5(true, 802480018, new uu00(list2, (euy) obj3, (Function1) obj2, i)));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ur(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
    }

    public /* synthetic */ ur(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = i;
    }
}
