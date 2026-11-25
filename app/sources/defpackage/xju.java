package defpackage;

import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xju implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SavedActivity c;

    public /* synthetic */ xju(SavedActivity savedActivity, byte b) {
        this.b = b;
        this.c = savedActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        SavedActivity savedActivity = this.c;
        switch (b) {
            case 0:
                return savedActivity.getViewModelStore();
            case 1:
                return savedActivity.getDefaultViewModelCreationExtras();
            case 2:
                return savedActivity.getViewModelStore();
            case 3:
                return savedActivity.getDefaultViewModelCreationExtras();
            case 4:
                return savedActivity.getViewModelStore();
            case 5:
                return savedActivity.getDefaultViewModelCreationExtras();
            case 6:
                return savedActivity.getViewModelStore();
            case 7:
                return savedActivity.getDefaultViewModelCreationExtras();
            case 8:
                return savedActivity.getViewModelStore();
            case 9:
                return savedActivity.getDefaultViewModelCreationExtras();
            case 10:
                return savedActivity.getViewModelStore();
            default:
                return savedActivity.getDefaultViewModelCreationExtras();
        }
    }
}
