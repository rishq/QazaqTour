package defpackage;

import com.alltrails.alltrails.community.localfeed.search.ui.LocalFeedSearchFragment;
import com.alltrails.alltrails.sync.workmanager.liveshare.LiveShareSendMissedDataWorker;
import com.alltrails.alltrails.ui.ads.InterstitialAdActivity;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import com.alltrails.alltrails.ui.record.liveshare.LiveShareSettingsFragment;
import com.google.android.material.timepicker.MaterialTimePicker;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h2f extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h2f(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new h2f((jqw) obj2, continuation, (byte) 0);
            case 1:
                h2f h2fVar = new h2f((vhi) obj2, continuation, (byte) 1);
                h2fVar.i = ((Boolean) obj).booleanValue();
                return h2fVar;
            case 2:
                return new h2f((s7f) obj2, continuation, (byte) 2);
            case 3:
                return new h2f((nff) obj2, continuation, (byte) 3);
            case 4:
                return new h2f((ukf) obj2, continuation, (byte) 4);
            case 5:
                return new h2f((vof) obj2, continuation, (byte) 5);
            case 6:
                return new h2f((HomepageActivity) obj2, continuation, (byte) 6);
            case 7:
                return new h2f((HomepageFragment) obj2, continuation, (byte) 7);
            case 8:
                return new h2f((n1g) obj2, continuation, (byte) 8);
            case 9:
                return new h2f((hag) obj2, continuation, (byte) 9);
            case 10:
                return new h2f((uhg) obj2, continuation, (byte) 10);
            case 11:
                return new h2f((mlg) obj2, continuation, (byte) 11);
            case 12:
                return new h2f((tuc) obj2, continuation, (byte) 12);
            case 13:
                return new h2f((uqg) obj2, continuation, HttpConstants.CR);
            case 14:
                return new h2f((InterstitialAdActivity) obj2, continuation, (byte) 14);
            case 15:
                return new h2f((tuc) obj2, continuation, (byte) 15);
            case 16:
                return new h2f((zt9) obj2, continuation, (byte) 16);
            case 17:
                return new h2f((fqw) obj2, continuation, (byte) 17);
            case 18:
                return new h2f((uqh) obj2, continuation, (byte) 18);
            case 19:
                return new h2f((p9b) obj2, continuation, (byte) 19);
            case 20:
                return new h2f((anc) obj2, continuation, (byte) 20);
            case 21:
                return new h2f((k3l) obj2, continuation, (byte) 21);
            case 22:
                return new h2f((dti) obj2, continuation, (byte) 22);
            case 23:
                return new h2f((gvi) obj2, continuation, (byte) 23);
            case 24:
                return new h2f((LiveShareSendMissedDataWorker) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new h2f((LiveShareSettingsFragment) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new h2f((MaterialTimePicker) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new h2f((LocalFeedSearchFragment) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new h2f((n9j) obj2, continuation, (byte) 28);
            default:
                return new h2f((qaj) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((h2f) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((h2f) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((h2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:409:0x0904  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:408:0x0902 -> B:411:0x0906). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:409:0x0904
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 2384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h2f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
