package defpackage;

import com.qazaqtour.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xlc {
    private static final long FEED_HEADER_ITEM_ID = UUID.randomUUID().getLeastSignificantBits();

    public static final ckc toAnalyticsContext(vlc vlcVar) {
        vlcVar.getClass();
        if (vlcVar != null) {
            if (vlcVar instanceof vlc.a) {
                vlc.a aVar = (vlc.a) vlcVar;
                return new ckc(aVar.getErrorMessage(), aVar.getProperties().getName(), aVar.getProperties().getId(), aVar.getProperties().getType());
            }
            if ((vlcVar instanceof vlc.b) || (vlcVar instanceof vlc.d) || (vlcVar instanceof vlc.c)) {
                ckc ckcVar = ckc.e;
                return ckc.e;
            }
        }
        k530.a();
        return null;
    }

    public static final ikc toHeaderUiModel(vlc vlcVar, final CommunityFeedConfiguration communityFeedConfiguration, boolean z, final Function1<? super CommunityFeedConfiguration, Unit> function1) {
        vlcVar.getClass();
        communityFeedConfiguration.getClass();
        function1.getClass();
        if (vlcVar instanceof vlc.a) {
            long j = FEED_HEADER_ITEM_ID;
            vlc.a aVar = (vlc.a) vlcVar;
            String title = aVar.getTitle();
            String subtitle = aVar.getSubtitle();
            String errorMessage = aVar.getErrorMessage();
            final byte b = 0;
            return new hkc(j, title, subtitle, ekc.a, errorMessage, new Function0() { // from class: wlc
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (b) {
                        case 0:
                            return xlc.toHeaderUiModel$lambda$0(function1, communityFeedConfiguration);
                        default:
                            return xlc.toHeaderUiModel$lambda$1(function1, communityFeedConfiguration);
                    }
                }
            });
        }
        if (vlcVar instanceof vlc.d) {
            if (z) {
                long j2 = FEED_HEADER_ITEM_ID;
                vlc.d dVar = (vlc.d) vlcVar;
                String title2 = dVar.getTitle();
                String subtitle2 = dVar.getSubtitle();
                final byte b2 = 1;
                return new hkc(j2, title2, subtitle2, dkc.a, "", new Function0() { // from class: wlc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (b2) {
                            case 0:
                                return xlc.toHeaderUiModel$lambda$0(function1, communityFeedConfiguration);
                            default:
                                return xlc.toHeaderUiModel$lambda$1(function1, communityFeedConfiguration);
                        }
                    }
                });
            }
        } else if (!(vlcVar instanceof vlc.b) && !(vlcVar instanceof vlc.c)) {
            k530.a();
            return null;
        }
        return gkc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toHeaderUiModel$lambda$0(Function1 function1, CommunityFeedConfiguration communityFeedConfiguration) {
        function1.invoke(communityFeedConfiguration);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toHeaderUiModel$lambda$1(Function1 function1, CommunityFeedConfiguration communityFeedConfiguration) {
        function1.invoke(communityFeedConfiguration);
        return Unit.a;
    }
}
