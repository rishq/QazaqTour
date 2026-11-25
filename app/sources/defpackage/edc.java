package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import com.qazaqtour.invalid.localmunity.feed.community.PagedCommunityFeedFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class edc implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ edc(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        xof xofVar;
        yof yofVar;
        byte b = this.b;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                fp9 fp9Var = (fp9) obj;
                float f = fp9Var.b;
                uhlVar.setValue(fp9Var);
                return Unit.a;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                uhlVar.setValue(bool);
                return Unit.a;
            case 2:
                uhlVar.setValue((q9f) obj);
                return Unit.a;
            case 3:
                eny enyVar = (eny) obj;
                enyVar.getClass();
                uhlVar.setValue(enyVar);
                return Unit.a;
            case 4:
                l72 l72Var = (l72) obj;
                l72Var.getClass();
                xof.Companion.getClass();
                if ((l72Var instanceof h72) || (l72Var instanceof j72)) {
                    xofVar = xof.Loading;
                } else if (l72Var instanceof i72) {
                    xofVar = xof.Error;
                } else {
                    if (!(l72Var instanceof k72)) {
                        k530.a();
                        return null;
                    }
                    xofVar = xof.Success;
                }
                uhlVar.setValue(xofVar);
                return Unit.a;
            case 5:
                ((k72) obj).getClass();
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 6:
                ((k72) obj).getClass();
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 7:
                eny enyVar2 = (eny) obj;
                enyVar2.getClass();
                if (enyVar2.b.f > 1) {
                    uhlVar.setValue(new fp9(2.0f));
                } else {
                    uhlVar.setValue(new fp9(12.0f));
                }
                return Unit.a;
            case 8:
                l72 l72Var2 = (l72) obj;
                l72Var2.getClass();
                if ((l72Var2 instanceof h72) || (l72Var2 instanceof j72)) {
                    yofVar = yof.Loading;
                } else if (l72Var2 instanceof i72) {
                    yofVar = yof.Error;
                } else {
                    if (!(l72Var2 instanceof k72)) {
                        k530.a();
                        return null;
                    }
                    yofVar = yof.Success;
                }
                uhlVar.setValue(yofVar);
                return Unit.a;
            case 9:
                ContentListFragment contentListFragment = (ContentListFragment) obj;
                contentListFragment.getClass();
                uhlVar.setValue(contentListFragment);
                return Unit.a;
            case 10:
                PagedCommunityFeedFragment pagedCommunityFeedFragment = (PagedCommunityFeedFragment) obj;
                pagedCommunityFeedFragment.getClass();
                uhlVar.setValue(pagedCommunityFeedFragment);
                return Unit.a;
            case 11:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                uhlVar.setValue(guhVar);
                return Unit.a;
            case 12:
                guh guhVar2 = (guh) obj;
                guhVar2.getClass();
                uhlVar.setValue(guhVar2);
                return Unit.a;
            case 13:
                eny enyVar3 = (eny) obj;
                enyVar3.getClass();
                uhlVar.setValue(enyVar3);
                return Unit.a;
            case 14:
                d9d d9dVar = (d9d) obj;
                d9dVar.getClass();
                uhlVar.setValue(d9dVar);
                return Unit.a;
            case 15:
                d9d d9dVar2 = (d9d) obj;
                d9dVar2.getClass();
                uhlVar.setValue(d9dVar2);
                return Unit.a;
            case 16:
                d9d d9dVar3 = (d9d) obj;
                d9dVar3.getClass();
                uhlVar.setValue(d9dVar3);
                return Unit.a;
            case 17:
                View view = (View) obj;
                view.getClass();
                uhlVar.setValue(view);
                return Unit.a;
            case 18:
                Bitmap bitmap = (Bitmap) obj;
                bitmap.getClass();
                uhlVar.setValue(bitmap);
                return Unit.a;
            case 19:
                int iIntValue = ((Integer) obj).intValue();
                cxk cxkVar = (cxk) uhlVar.getValue();
                cxkVar.getClass();
                uhlVar.setValue(cxk.a(cxkVar, iIntValue, null, 13));
                return Unit.a;
            case 20:
                uhlVar.setValue(Integer.valueOf(((Number) uhlVar.getValue()).intValue() + 1));
                return Unit.a;
            case 21:
                guh guhVar3 = (guh) obj;
                guhVar3.getClass();
                uhlVar.setValue(guhVar3);
                return Unit.a;
            case 22:
                guh guhVar4 = (guh) obj;
                guhVar4.getClass();
                guh guhVarT = guhVar4.T();
                uhlVar.setValue(new z1o(guhVarT != null ? guhVarT.w(guhVar4, 0L) : 0L));
                return Unit.a;
            case 23:
                String str = (String) obj;
                str.getClass();
                uhlVar.setValue(str);
                return Unit.a;
            case 24:
                ((Boolean) obj).getClass();
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((k72) obj).getClass();
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                eny enyVar4 = (eny) obj;
                enyVar4.getClass();
                if (enyVar4.b.f == 3) {
                    uhlVar.setValue(Boolean.TRUE);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                uhlVar.setValue(bool2);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                uhlVar.setValue(bool3);
                return Unit.a;
            default:
                String str2 = (String) obj;
                str2.getClass();
                uhlVar.setValue(str2);
                return Unit.a;
        }
    }
}
