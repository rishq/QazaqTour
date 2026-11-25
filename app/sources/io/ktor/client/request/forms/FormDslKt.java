package io.ktor.client.request.forms;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.bwc;
import defpackage.em3;
import defpackage.jud;
import defpackage.lr6;
import defpackage.ssw;
import defpackage.zgw;
import io.ktor.client.request.forms.FormDslKt;
import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import io.ktor.http.HeaderValueWithParametersKt;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.PartData;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001a\u0010\u0002\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000\"\u0006\u0012\u0002\b\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a,\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\u0005\u0010\f\u001a]\u0010\u0015\u001a\u00020\t*\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0019\b\u0004\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0004 \u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a_\u0010\u0015\u001a\u00020\t*\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0005 \u0001¢\u0006\u0004\b\u0015\u0010\u001a\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001b"}, d2 = {"", "Lio/ktor/client/request/forms/FormPart;", "values", "", "Lio/ktor/http/content/PartData;", "formData", "([Lio/ktor/client/request/forms/FormPart;)Ljava/util/List;", "Lkotlin/Function1;", "Lio/ktor/client/request/forms/FormBuilder;", "", "Lr5c;", "block", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", Action.KEY_ATTRIBUTE, "Lio/ktor/http/Headers;", "headers", "", ContentDisposition.Parameters.Size, "Lzgw;", "bodyBuilder", RtspHeaders.Values.APPEND, "(Lio/ktor/client/request/forms/FormBuilder;Ljava/lang/String;Lio/ktor/http/Headers;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", ContentDisposition.Parameters.FileName, "Lio/ktor/http/ContentType;", "contentType", "(Lio/ktor/client/request/forms/FormBuilder;Ljava/lang/String;Ljava/lang/String;Lio/ktor/http/ContentType;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FormDslKt {

    /* JADX INFO: renamed from: io.ktor.client.request.forms.FormDslKt$append$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    public static final class AnonymousClass1 implements Function0<ssw> {
        final /* synthetic */ Function1<zgw, Unit> $bodyBuilder;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super zgw, Unit> function1) {
            this.$bodyBuilder = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ssw invoke() {
            Function1<zgw, Unit> function1 = this.$bodyBuilder;
            em3 em3Var = new em3();
            function1.invoke(em3Var);
            return em3Var;
        }
    }

    public static final void append(FormBuilder formBuilder, String str, String str2, ContentType contentType, Long l, Function1<? super zgw, Unit> function1) {
        formBuilder.getClass();
        str.getClass();
        str2.getClass();
        function1.getClass();
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        headersBuilder.set(httpHeaders.getContentDisposition(), "filename=" + HeaderValueWithParametersKt.escapeIfNeeded(str2));
        if (contentType != null) {
            headersBuilder.set(httpHeaders.getContentType(), contentType.toString());
        }
        formBuilder.append(new FormPart(str, new InputProvider(l, new AnonymousClass1(function1)), headersBuilder.build()));
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, Headers headers, Long l, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            headers = Headers.INSTANCE.getEmpty();
        }
        if ((i & 4) != 0) {
            l = null;
        }
        formBuilder.getClass();
        str.getClass();
        headers.getClass();
        function1.getClass();
        formBuilder.append(new FormPart(str, new InputProvider(l, new AnonymousClass1(function1)), headers));
    }

    public static final List<PartData> formData(FormPart<?>... formPartArr) {
        PartData binaryChannelItem;
        formPartArr.getClass();
        ArrayList arrayList = new ArrayList();
        final byte b = 0;
        for (FormPart<?> formPart : formPartArr) {
            String strComponent1 = formPart.getKey();
            Object objComponent2 = formPart.component2();
            Headers headersComponent3 = formPart.getHeaders();
            final byte b2 = 1;
            HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
            HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
            headersBuilder.append(httpHeaders.getContentDisposition(), "form-data; name=" + HeaderValueWithParametersKt.escapeIfNeeded(strComponent1));
            headersBuilder.appendAll(headersComponent3);
            if (objComponent2 instanceof String) {
                binaryChannelItem = new PartData.FormItem((String) objComponent2, new bwc((byte) 8), headersBuilder.build());
            } else if (objComponent2 instanceof Number) {
                binaryChannelItem = new PartData.FormItem(objComponent2.toString(), new bwc((byte) 9), headersBuilder.build());
            } else if (objComponent2 instanceof Boolean) {
                binaryChannelItem = new PartData.FormItem(String.valueOf(((Boolean) objComponent2).booleanValue()), new bwc((byte) 10), headersBuilder.build());
            } else if (objComponent2 instanceof byte[]) {
                headersBuilder.append(httpHeaders.getContentLength(), String.valueOf(((byte[]) objComponent2).length));
                binaryChannelItem = new PartData.BinaryItem(new jud(objComponent2), new bwc((byte) 11), headersBuilder.build());
            } else if (objComponent2 instanceof ssw) {
                if (objComponent2 instanceof em3) {
                    headersBuilder.append(httpHeaders.getContentLength(), String.valueOf(ByteReadPacketKt.getRemaining((ssw) objComponent2)));
                }
                final ssw sswVar = (ssw) objComponent2;
                binaryChannelItem = new PartData.BinaryItem(new Function0() { // from class: kud
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b;
                        ssw sswVar2 = sswVar;
                        switch (b3) {
                            case 0:
                                return FormDslKt.formData$lambda$9$lambda$6(sswVar2);
                            default:
                                return FormDslKt.formData$lambda$9$lambda$7(sswVar2);
                        }
                    }
                }, new Function0() { // from class: kud
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b2;
                        ssw sswVar2 = sswVar;
                        switch (b3) {
                            case 0:
                                return FormDslKt.formData$lambda$9$lambda$6(sswVar2);
                            default:
                                return FormDslKt.formData$lambda$9$lambda$7(sswVar2);
                        }
                    }
                }, headersBuilder.build());
            } else if (objComponent2 instanceof InputProvider) {
                InputProvider inputProvider = (InputProvider) objComponent2;
                Long size = inputProvider.getSize();
                if (size != null) {
                    headersBuilder.append(httpHeaders.getContentLength(), size.toString());
                }
                binaryChannelItem = new PartData.BinaryItem(inputProvider.getBlock(), new bwc((byte) 12), headersBuilder.build());
            } else {
                if (!(objComponent2 instanceof ChannelProvider)) {
                    lr6.i(objComponent2, "Unknown form content type: ");
                    return null;
                }
                ChannelProvider channelProvider = (ChannelProvider) objComponent2;
                Long size2 = channelProvider.getSize();
                if (size2 != null) {
                    headersBuilder.append(httpHeaders.getContentLength(), size2.toString());
                }
                binaryChannelItem = new PartData.BinaryChannelItem(channelProvider.getBlock(), headersBuilder.build());
            }
            arrayList.add(binaryChannelItem);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ssw formData$lambda$9$lambda$4(Object obj) {
        return ByteReadPacketKt.ByteReadPacket$default((byte[]) obj, 0, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ssw formData$lambda$9$lambda$6(Object obj) {
        return ((ssw) obj).peek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit formData$lambda$9$lambda$7(Object obj) throws Exception {
        ((ssw) obj).close();
        return Unit.a;
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, String str2, ContentType contentType, Long l, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            contentType = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        append(formBuilder, str, str2, contentType, l, function1);
    }

    public static final void append(FormBuilder formBuilder, String str, Headers headers, Long l, Function1<? super zgw, Unit> function1) {
        formBuilder.getClass();
        str.getClass();
        headers.getClass();
        function1.getClass();
        formBuilder.append(new FormPart(str, new InputProvider(l, new AnonymousClass1(function1)), headers));
    }

    public static final List<PartData> formData(Function1<? super FormBuilder, Unit> function1) {
        function1.getClass();
        FormBuilder formBuilder = new FormBuilder();
        function1.invoke(formBuilder);
        FormPart[] formPartArr = (FormPart[]) formBuilder.build$ktor_client_core().toArray(new FormPart[0]);
        return formData((FormPart<?>[]) Arrays.copyOf(formPartArr, formPartArr.length));
    }
}
