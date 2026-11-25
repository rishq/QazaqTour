package defpackage;

import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qju implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SavedActivity c;

    public /* synthetic */ qju(SavedActivity savedActivity, byte b) {
        this.b = b;
        this.c = savedActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        SavedActivity savedActivity = this.c;
        switch (b) {
            case 0:
                int i = SavedActivity.y1;
                ((q5z) savedActivity.Z.getValue()).E6(a.c(Tooltip.Saved.ProfileMoved.INSTANCE));
                wd0 analyticsId = uo1.SAVED.getAnalyticsId();
                if (analyticsId == null) {
                    analyticsId = wd0.Unknown;
                }
                gn.h(savedActivity, analyticsId);
                return Unit.a;
            case 1:
                int i2 = SavedActivity.y1;
                return savedActivity.Y();
            case 2:
                int i3 = SavedActivity.y1;
                return savedActivity.Y();
            case 3:
                int i4 = SavedActivity.y1;
                return savedActivity.Y();
            case 4:
                int i5 = SavedActivity.y1;
                return savedActivity.Y();
            case 5:
                int i6 = SavedActivity.y1;
                return savedActivity.Y();
            case 6:
                int i7 = SavedActivity.y1;
                return savedActivity.Y();
            case 7:
                int i8 = SavedActivity.y1;
                y supportFragmentManager = savedActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                return new q06(savedActivity, supportFragmentManager);
            default:
                if (savedActivity.getSupportFragmentManager().K() > 0) {
                    savedActivity.getSupportFragmentManager().X();
                }
                return Unit.a;
        }
    }
}
