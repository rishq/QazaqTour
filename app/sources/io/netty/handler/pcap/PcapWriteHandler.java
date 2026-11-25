package io.netty.handler.pcap;

import ch.qos.logback.core.CoreConstants;
import defpackage.bwm;
import defpackage.k530;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.DatagramPacket;
import io.netty.channel.socket.ServerSocketChannel;
import io.netty.channel.socket.SocketChannel;
import io.netty.util.NetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class PcapWriteHandler extends ChannelDuplexHandler implements Closeable {
    private final boolean captureZeroByte;
    private ChannelType channelType;
    private InetSocketAddress handlerAddr;
    private InetSocketAddress initiatorAddr;
    private boolean isServerPipeline;
    private final InternalLogger logger;
    private final OutputStream outputStream;
    private PcapWriter pCapWriter;
    private long receiveSegmentNumber;
    private long sendSegmentNumber;
    private final boolean sharedOutputStream;
    private final AtomicReference<State> state;
    private final boolean writePcapGlobalHeader;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Builder {
        private boolean captureZeroByte;
        private ChannelType channelType;
        private InetSocketAddress handlerAddr;
        private InetSocketAddress initiatorAddr;
        private boolean isServerPipeline;
        private boolean sharedOutputStream;
        private boolean writePcapGlobalHeader;

        private Builder() {
            this.writePcapGlobalHeader = true;
        }

        public PcapWriteHandler build(OutputStream outputStream) {
            ObjectUtil.checkNotNull(outputStream, "outputStream");
            return new PcapWriteHandler(this, outputStream);
        }

        public Builder captureZeroByte(boolean z) {
            this.captureZeroByte = z;
            return this;
        }

        public Builder forceTcpChannel(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, boolean z) {
            this.channelType = ChannelType.TCP;
            this.handlerAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress, "serverAddress");
            this.initiatorAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress2, "clientAddress");
            this.isServerPipeline = z;
            return this;
        }

        public Builder forceUdpChannel(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
            this.channelType = ChannelType.UDP;
            this.handlerAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress2, "remoteAddress");
            this.initiatorAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress, "localAddress");
            return this;
        }

        public Builder sharedOutputStream(boolean z) {
            this.sharedOutputStream = z;
            return this;
        }

        public Builder writePcapGlobalHeader(boolean z) {
            this.writePcapGlobalHeader = z;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum ChannelType {
        TCP,
        UDP
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class WildcardAddressHolder {
        static final InetAddress wildcard4;
        static final InetAddress wildcard6;

        static {
            try {
                wildcard4 = InetAddress.getByAddress(new byte[4]);
                wildcard6 = InetAddress.getByAddress(new byte[16]);
            } catch (UnknownHostException e) {
                k530.h(e);
            }
        }

        private WildcardAddressHolder() {
        }
    }

    private PcapWriteHandler(Builder builder, OutputStream outputStream) {
        this.logger = InternalLoggerFactory.getInstance((Class<?>) PcapWriteHandler.class);
        this.sendSegmentNumber = 1L;
        this.receiveSegmentNumber = 1L;
        this.state = new AtomicReference<>(State.INIT);
        this.outputStream = outputStream;
        this.captureZeroByte = builder.captureZeroByte;
        this.sharedOutputStream = builder.sharedOutputStream;
        this.writePcapGlobalHeader = builder.writePcapGlobalHeader;
        this.channelType = builder.channelType;
        this.handlerAddr = builder.handlerAddr;
        this.initiatorAddr = builder.initiatorAddr;
        this.isServerPipeline = builder.isServerPipeline;
    }

    public static Builder builder() {
        return new Builder();
    }

    private void completeTCPWrite(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, ByteBuf byteBuf, ByteBufAllocator byteBufAllocator, ChannelHandlerContext channelHandlerContext) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer();
        ByteBuf byteBufBuffer2 = byteBufAllocator.buffer();
        ByteBuf byteBufBuffer3 = byteBufAllocator.buffer();
        try {
            try {
                if (!(inetSocketAddress.getAddress() instanceof Inet4Address) || !(inetSocketAddress2.getAddress() instanceof Inet4Address)) {
                    if ((inetSocketAddress.getAddress() instanceof Inet6Address) && (inetSocketAddress2.getAddress() instanceof Inet6Address)) {
                        IPPacket.writeTCPv6(byteBufBuffer, byteBuf, inetSocketAddress.getAddress().getAddress(), inetSocketAddress2.getAddress().getAddress());
                        EthernetPacket.writeIPv6(byteBufBuffer2, byteBufBuffer);
                    } else {
                        this.logger.error("Source and Destination IP Address versions are not same. Source Address: {}, Destination Address: {}", inetSocketAddress.getAddress(), inetSocketAddress2.getAddress());
                    }
                }
                IPPacket.writeTCPv4(byteBufBuffer, byteBuf, NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress.getAddress()), NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress2.getAddress()));
                EthernetPacket.writeIPv4(byteBufBuffer2, byteBufBuffer);
                this.pCapWriter.writePacket(byteBufBuffer3, byteBufBuffer2);
            } catch (IOException e) {
                this.logger.error("Caught Exception While Writing Packet into Pcap", (Throwable) e);
                channelHandlerContext.fireExceptionCaught((Throwable) e);
            }
        } finally {
            byteBufBuffer.release();
            byteBufBuffer2.release();
            byteBufBuffer3.release();
        }
    }

    private void completeUDPWrite(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, ByteBuf byteBuf, ByteBufAllocator byteBufAllocator, ChannelHandlerContext channelHandlerContext) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer();
        ByteBuf byteBufBuffer2 = byteBufAllocator.buffer();
        ByteBuf byteBufBuffer3 = byteBufAllocator.buffer();
        try {
            try {
                if (!(inetSocketAddress.getAddress() instanceof Inet4Address) || !(inetSocketAddress2.getAddress() instanceof Inet4Address)) {
                    if ((inetSocketAddress.getAddress() instanceof Inet6Address) && (inetSocketAddress2.getAddress() instanceof Inet6Address)) {
                        IPPacket.writeUDPv6(byteBufBuffer, byteBuf, inetSocketAddress.getAddress().getAddress(), inetSocketAddress2.getAddress().getAddress());
                        EthernetPacket.writeIPv6(byteBufBuffer2, byteBufBuffer);
                    } else {
                        this.logger.error("Source and Destination IP Address versions are not same. Source Address: {}, Destination Address: {}", inetSocketAddress.getAddress(), inetSocketAddress2.getAddress());
                    }
                }
                IPPacket.writeUDPv4(byteBufBuffer, byteBuf, NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress.getAddress()), NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress2.getAddress()));
                EthernetPacket.writeIPv4(byteBufBuffer2, byteBufBuffer);
                this.pCapWriter.writePacket(byteBufBuffer3, byteBufBuffer2);
            } catch (IOException e) {
                this.logger.error("Caught Exception While Writing Packet into Pcap", (Throwable) e);
                channelHandlerContext.fireExceptionCaught((Throwable) e);
            }
        } finally {
            byteBufBuffer.release();
            byteBufBuffer2.release();
            byteBufBuffer3.release();
        }
    }

    private static InetSocketAddress getLocalAddress(Channel channel, InetSocketAddress inetSocketAddress) {
        InetSocketAddress inetSocketAddress2 = (InetSocketAddress) channel.localAddress();
        if (inetSocketAddress != null && inetSocketAddress2.getAddress().isAnyLocalAddress()) {
            if ((inetSocketAddress2.getAddress() instanceof Inet4Address) && (inetSocketAddress.getAddress() instanceof Inet6Address)) {
                return new InetSocketAddress(WildcardAddressHolder.wildcard6, inetSocketAddress2.getPort());
            }
            if ((inetSocketAddress2.getAddress() instanceof Inet6Address) && (inetSocketAddress.getAddress() instanceof Inet4Address)) {
                return new InetSocketAddress(WildcardAddressHolder.wildcard4, inetSocketAddress2.getPort());
            }
        }
        return inetSocketAddress2;
    }

    private void handleTCP(ChannelHandlerContext channelHandlerContext, Object obj, boolean z) throws Throwable {
        if (!(obj instanceof ByteBuf)) {
            this.logger.debug("Discarding Pcap Write for TCP Object: {}", obj);
            return;
        }
        ByteBuf byteBuf = (ByteBuf) obj;
        int i = byteBuf.readableBytes();
        if (i == 0 && !this.captureZeroByte) {
            this.logger.debug("Discarding Zero Byte TCP Packet. isWriteOperation {}", Boolean.valueOf(z));
            return;
        }
        ByteBufAllocator byteBufAllocatorAlloc = channelHandlerContext.alloc();
        if (i == 0) {
            handleTcpPacket(channelHandlerContext, byteBuf, z, byteBufAllocatorAlloc);
            return;
        }
        for (int i2 = 0; i2 < i; i2 += 65495) {
            handleTcpPacket(channelHandlerContext, byteBuf.slice(i2, Math.min(65495, i - i2)), z, byteBufAllocatorAlloc);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [io.netty.handler.pcap.PcapWriteHandler] */
    /* JADX WARN: Type inference failed for: r1v0, types: [io.netty.buffer.ByteBuf] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.netty.util.ReferenceCounted] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [io.netty.util.ReferenceCounted] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    private void handleTcpPacket(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, boolean z, ByteBufAllocator byteBufAllocator) throws Throwable {
        InetSocketAddress inetSocketAddress;
        InetSocketAddress inetSocketAddress2;
        ?? r1;
        ?? r3;
        InetSocketAddress inetSocketAddress3;
        InetSocketAddress inetSocketAddress4;
        ?? Buffer = byteBufAllocator.buffer();
        int i = byteBuf.readableBytes();
        boolean z2 = this.isServerPipeline;
        try {
            try {
                if (z) {
                    if (z2) {
                        inetSocketAddress3 = this.handlerAddr;
                        inetSocketAddress4 = this.initiatorAddr;
                    } else {
                        inetSocketAddress3 = this.initiatorAddr;
                        inetSocketAddress4 = this.handlerAddr;
                    }
                    InetSocketAddress inetSocketAddress5 = inetSocketAddress4;
                    long j = this.sendSegmentNumber;
                    long j2 = this.receiveSegmentNumber;
                    int port = inetSocketAddress3.getPort();
                    int port2 = inetSocketAddress5.getPort();
                    TCPPacket.TCPFlag tCPFlag = TCPPacket.TCPFlag.ACK;
                    TCPPacket.writePacket(Buffer, byteBuf, j, j2, port, port2, tCPFlag);
                    InetSocketAddress inetSocketAddress6 = inetSocketAddress3;
                    completeTCPWrite(inetSocketAddress6, inetSocketAddress5, Buffer, byteBufAllocator, channelHandlerContext);
                    logTCP(true, i, this.sendSegmentNumber, this.receiveSegmentNumber, inetSocketAddress6, inetSocketAddress5, false);
                    long jIncrementUintSegmentNumber = incrementUintSegmentNumber(this.sendSegmentNumber, i);
                    this.sendSegmentNumber = jIncrementUintSegmentNumber;
                    TCPPacket.writePacket(Buffer, null, this.receiveSegmentNumber, jIncrementUintSegmentNumber, inetSocketAddress5.getPort(), inetSocketAddress6.getPort(), tCPFlag);
                    completeTCPWrite(inetSocketAddress5, inetSocketAddress6, Buffer, byteBufAllocator, channelHandlerContext);
                    r1 = Buffer;
                    r3 = 1;
                    logTCP(true, i, this.sendSegmentNumber, this.receiveSegmentNumber, inetSocketAddress5, inetSocketAddress6, true);
                } else {
                    if (z2) {
                        inetSocketAddress = this.initiatorAddr;
                        inetSocketAddress2 = this.handlerAddr;
                    } else {
                        inetSocketAddress = this.handlerAddr;
                        inetSocketAddress2 = this.initiatorAddr;
                    }
                    InetSocketAddress inetSocketAddress7 = inetSocketAddress2;
                    long j3 = this.receiveSegmentNumber;
                    long j4 = this.sendSegmentNumber;
                    int port3 = inetSocketAddress.getPort();
                    int port4 = inetSocketAddress7.getPort();
                    TCPPacket.TCPFlag tCPFlag2 = TCPPacket.TCPFlag.ACK;
                    TCPPacket.writePacket(Buffer, byteBuf, j3, j4, port3, port4, tCPFlag2);
                    InetSocketAddress inetSocketAddress8 = inetSocketAddress;
                    completeTCPWrite(inetSocketAddress8, inetSocketAddress7, Buffer, byteBufAllocator, channelHandlerContext);
                    logTCP(false, i, this.receiveSegmentNumber, this.sendSegmentNumber, inetSocketAddress8, inetSocketAddress7, false);
                    long jIncrementUintSegmentNumber2 = incrementUintSegmentNumber(this.receiveSegmentNumber, i);
                    this.receiveSegmentNumber = jIncrementUintSegmentNumber2;
                    TCPPacket.writePacket(Buffer, null, this.sendSegmentNumber, jIncrementUintSegmentNumber2, inetSocketAddress7.getPort(), inetSocketAddress8.getPort(), tCPFlag2);
                    completeTCPWrite(inetSocketAddress7, inetSocketAddress8, Buffer, byteBufAllocator, channelHandlerContext);
                    r1 = Buffer;
                    r3 = 0;
                    logTCP(false, i, this.sendSegmentNumber, this.receiveSegmentNumber, inetSocketAddress7, inetSocketAddress8, true);
                }
                r1.release();
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                Buffer.release();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            Buffer = r3;
            Throwable th4 = th;
            Buffer.release();
            throw th4;
        }
    }

    private void handleUDP(ChannelHandlerContext channelHandlerContext, Object obj, boolean z) {
        ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer();
        try {
            if (obj instanceof DatagramPacket) {
                if (((DatagramPacket) obj).content().readableBytes() == 0 && !this.captureZeroByte) {
                    this.logger.debug("Discarding Zero Byte UDP Packet");
                    return;
                }
                if (((DatagramPacket) obj).content().readableBytes() > 65507) {
                    this.logger.warn("Unable to write UDP packet to PCAP. Payload of size {} exceeds max size of 65507");
                    return;
                }
                DatagramPacket datagramPacketDuplicate = ((DatagramPacket) obj).duplicate();
                InetSocketAddress inetSocketAddressSender = datagramPacketDuplicate.sender();
                InetSocketAddress inetSocketAddressRecipient = datagramPacketDuplicate.recipient();
                if (inetSocketAddressSender == null) {
                    inetSocketAddressSender = getLocalAddress(channelHandlerContext.channel(), inetSocketAddressRecipient);
                }
                InetSocketAddress inetSocketAddress = inetSocketAddressSender;
                this.logger.debug("Writing UDP Data of {} Bytes, isWriteOperation {}, Src Addr {}, Dst Addr {}", Integer.valueOf(datagramPacketDuplicate.content().readableBytes()), Boolean.valueOf(z), inetSocketAddress, inetSocketAddressRecipient);
                UDPPacket.writePacket(byteBufBuffer, datagramPacketDuplicate.content(), inetSocketAddress.getPort(), inetSocketAddressRecipient.getPort());
                completeUDPWrite(inetSocketAddress, inetSocketAddressRecipient, byteBufBuffer, channelHandlerContext.alloc(), channelHandlerContext);
            } else if (!(obj instanceof ByteBuf) || ((channelHandlerContext.channel() instanceof DatagramChannel) && !((DatagramChannel) channelHandlerContext.channel()).isConnected())) {
                this.logger.debug("Discarding Pcap Write for UDP Object: {}", obj);
            } else {
                if (((ByteBuf) obj).readableBytes() == 0 && !this.captureZeroByte) {
                    this.logger.debug("Discarding Zero Byte UDP Packet");
                    return;
                }
                if (((ByteBuf) obj).readableBytes() > 65507) {
                    this.logger.warn("Unable to write UDP packet to PCAP. Payload of size {} exceeds max size of 65507");
                    return;
                }
                ByteBuf byteBufDuplicate = ((ByteBuf) obj).duplicate();
                InetSocketAddress inetSocketAddress2 = z ? this.initiatorAddr : this.handlerAddr;
                InetSocketAddress inetSocketAddress3 = z ? this.handlerAddr : this.initiatorAddr;
                this.logger.debug("Writing UDP Data of {} Bytes, Src Addr {}, Dst Addr {}", Integer.valueOf(byteBufDuplicate.readableBytes()), inetSocketAddress2, inetSocketAddress3);
                UDPPacket.writePacket(byteBufBuffer, byteBufDuplicate, inetSocketAddress2.getPort(), inetSocketAddress3.getPort());
                completeUDPWrite(inetSocketAddress2, inetSocketAddress3, byteBufBuffer, channelHandlerContext.alloc(), channelHandlerContext);
            }
        } finally {
            byteBufBuffer.release();
        }
    }

    private static long incrementUintSegmentNumber(long j, int i) {
        return (j + ((long) i)) % 4294967296L;
    }

    private void initializeIfNecessary(ChannelHandlerContext channelHandlerContext) throws Exception {
        PcapWriteHandler pcapWriteHandler;
        ByteBuf byteBuf;
        if (this.state.get() != State.INIT) {
            return;
        }
        this.pCapWriter = new PcapWriter(this);
        if (this.channelType == null) {
            if (channelHandlerContext.channel() instanceof SocketChannel) {
                this.channelType = ChannelType.TCP;
                if (channelHandlerContext.channel().parent() instanceof ServerSocketChannel) {
                    this.isServerPipeline = true;
                    this.initiatorAddr = (InetSocketAddress) channelHandlerContext.channel().remoteAddress();
                    this.handlerAddr = getLocalAddress(channelHandlerContext.channel(), this.initiatorAddr);
                } else {
                    this.isServerPipeline = false;
                    this.handlerAddr = (InetSocketAddress) channelHandlerContext.channel().remoteAddress();
                    this.initiatorAddr = getLocalAddress(channelHandlerContext.channel(), this.handlerAddr);
                }
            } else if (channelHandlerContext.channel() instanceof DatagramChannel) {
                this.channelType = ChannelType.UDP;
                if (((DatagramChannel) channelHandlerContext.channel()).isConnected()) {
                    this.handlerAddr = (InetSocketAddress) channelHandlerContext.channel().remoteAddress();
                    this.initiatorAddr = getLocalAddress(channelHandlerContext.channel(), this.handlerAddr);
                }
            }
        }
        if (this.channelType == ChannelType.TCP) {
            this.logger.debug("Initiating Fake TCP 3-Way Handshake");
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer();
            try {
                int port = this.initiatorAddr.getPort();
                int port2 = this.handlerAddr.getPort();
                TCPPacket.TCPFlag tCPFlag = TCPPacket.TCPFlag.SYN;
                TCPPacket.writePacket(byteBufBuffer, null, 0L, 0L, port, port2, tCPFlag);
                byteBuf = byteBufBuffer;
                try {
                    completeTCPWrite(this.initiatorAddr, this.handlerAddr, byteBuf, channelHandlerContext.alloc(), channelHandlerContext);
                    int port3 = this.handlerAddr.getPort();
                    int port4 = this.initiatorAddr.getPort();
                    TCPPacket.TCPFlag tCPFlag2 = TCPPacket.TCPFlag.ACK;
                    TCPPacket.writePacket(byteBuf, null, 0L, 1L, port3, port4, tCPFlag, tCPFlag2);
                    completeTCPWrite(this.handlerAddr, this.initiatorAddr, byteBuf, channelHandlerContext.alloc(), channelHandlerContext);
                    byteBufBuffer = byteBuf;
                    TCPPacket.writePacket(byteBufBuffer, null, 1L, 1L, this.initiatorAddr.getPort(), this.handlerAddr.getPort(), tCPFlag2);
                    byteBuf = byteBufBuffer;
                    pcapWriteHandler = this;
                    pcapWriteHandler.completeTCPWrite(this.initiatorAddr, this.handlerAddr, byteBuf, channelHandlerContext.alloc(), channelHandlerContext);
                    byteBuf.release();
                    pcapWriteHandler.logger.debug("Finished Fake TCP 3-Way Handshake");
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    byteBuf.release();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                byteBuf = byteBufBuffer;
            }
        } else {
            pcapWriteHandler = this;
        }
        pcapWriteHandler.state.set(State.WRITING);
    }

    private void logDiscard() {
        this.logger.warn("Discarding pcap write because channel type is unknown. The channel this handler is registered on is not a SocketChannel or DatagramChannel, so the inference does not work. Please call forceTcpChannel or forceUdpChannel before registering the handler.");
    }

    private void logTCP(boolean z, int i, long j, long j2, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, boolean z2) {
        if (this.logger.isDebugEnabled()) {
            InternalLogger internalLogger = this.logger;
            if (z2) {
                internalLogger.debug("Writing TCP ACK, isWriteOperation {}, Segment Number {}, Ack Number {}, Src Addr {}, Dst Addr {}", Boolean.valueOf(z), Long.valueOf(j), Long.valueOf(j2), inetSocketAddress2, inetSocketAddress);
            } else {
                internalLogger.debug("Writing TCP Data of {} Bytes, isWriteOperation {}, Segment Number {}, Ack Number {}, Src Addr {}, Dst Addr {}", Integer.valueOf(i), Boolean.valueOf(z), Long.valueOf(j), Long.valueOf(j2), inetSocketAddress, inetSocketAddress2);
            }
        }
    }

    public static void writeGlobalHeader(OutputStream outputStream) throws IOException {
        PcapHeaders.writeGlobalHeader(outputStream);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        initializeIfNecessary(channelHandlerContext);
        super.channelActive(channelHandlerContext);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        if (this.state.get() == State.INIT) {
            initializeIfNecessary(channelHandlerContext);
        }
        if (this.state.get() == State.WRITING) {
            ChannelType channelType = this.channelType;
            if (channelType == ChannelType.TCP) {
                handleTCP(channelHandlerContext, obj, false);
            } else if (channelType == ChannelType.UDP) {
                handleUDP(channelHandlerContext, obj, false);
            } else {
                logDiscard();
            }
        }
        super.channelRead(channelHandlerContext, obj);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.state.get() == State.CLOSED) {
            this.logger.debug("PcapWriterHandler is already closed");
            return;
        }
        PcapWriter pcapWriter = this.pCapWriter;
        if (pcapWriter == null) {
            pcapWriter = new PcapWriter(this);
            this.pCapWriter = pcapWriter;
        }
        pcapWriter.close();
        markClosed();
        this.logger.debug("PcapWriterHandler is now closed");
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler, io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) throws Exception {
        PcapWriteHandler pcapWriteHandler;
        ChannelHandlerContext channelHandlerContext2;
        ByteBuf byteBuf;
        if (this.channelType == ChannelType.TCP && this.state.get() == State.WRITING) {
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer();
            try {
                TCPPacket.writePacket(byteBufBuffer, null, this.sendSegmentNumber, this.receiveSegmentNumber, this.initiatorAddr.getPort(), this.handlerAddr.getPort(), TCPPacket.TCPFlag.RST, TCPPacket.TCPFlag.ACK);
                channelHandlerContext2 = channelHandlerContext;
                byteBuf = byteBufBuffer;
                pcapWriteHandler = this;
                try {
                    pcapWriteHandler.completeTCPWrite(this.initiatorAddr, this.handlerAddr, byteBuf, channelHandlerContext.alloc(), channelHandlerContext2);
                    byteBuf.release();
                    pcapWriteHandler.logger.debug("Sent Fake TCP RST to close connection");
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    byteBuf.release();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                byteBuf = byteBufBuffer;
            }
        } else {
            pcapWriteHandler = this;
            channelHandlerContext2 = channelHandlerContext;
        }
        pcapWriteHandler.close();
        channelHandlerContext2.fireExceptionCaught(th);
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.channelType == ChannelType.TCP && this.state.get() == State.WRITING) {
            this.logger.debug("Starting Fake TCP FIN+ACK Flow to close connection");
            ByteBufAllocator byteBufAllocatorAlloc = channelHandlerContext.alloc();
            ByteBuf byteBufBuffer = byteBufAllocatorAlloc.buffer();
            try {
                boolean z = this.isServerPipeline;
                long j = z ? this.receiveSegmentNumber : this.sendSegmentNumber;
                long j2 = z ? this.sendSegmentNumber : this.receiveSegmentNumber;
                int port = this.initiatorAddr.getPort();
                int port2 = this.handlerAddr.getPort();
                TCPPacket.TCPFlag tCPFlag = TCPPacket.TCPFlag.FIN;
                TCPPacket.TCPFlag tCPFlag2 = TCPPacket.TCPFlag.ACK;
                ByteBuf byteBuf = byteBufBuffer;
                try {
                    TCPPacket.writePacket(byteBuf, null, j, j2, port, port2, tCPFlag, tCPFlag2);
                    completeTCPWrite(this.initiatorAddr, this.handlerAddr, byteBufBuffer, byteBufAllocatorAlloc, channelHandlerContext);
                    TCPPacket.writePacket(byteBufBuffer, null, j2, j, this.handlerAddr.getPort(), this.initiatorAddr.getPort(), tCPFlag, tCPFlag2);
                    completeTCPWrite(this.handlerAddr, this.initiatorAddr, byteBufBuffer, byteBufAllocatorAlloc, channelHandlerContext);
                    this.sendSegmentNumber = incrementUintSegmentNumber(this.sendSegmentNumber, 1);
                    long jIncrementUintSegmentNumber = incrementUintSegmentNumber(this.receiveSegmentNumber, 1);
                    this.receiveSegmentNumber = jIncrementUintSegmentNumber;
                    boolean z2 = this.isServerPipeline;
                    long j3 = z2 ? jIncrementUintSegmentNumber : this.sendSegmentNumber;
                    if (z2) {
                        jIncrementUintSegmentNumber = this.sendSegmentNumber;
                    }
                    byteBuf = byteBufBuffer;
                    TCPPacket.writePacket(byteBuf, null, j3, jIncrementUintSegmentNumber, this.initiatorAddr.getPort(), this.handlerAddr.getPort(), tCPFlag2);
                    completeTCPWrite(this.initiatorAddr, this.handlerAddr, byteBufBuffer, byteBufAllocatorAlloc, channelHandlerContext);
                    byteBufBuffer.release();
                    this.logger.debug("Finished Fake TCP FIN+ACK Flow to close connection");
                } catch (Throwable th) {
                    th = th;
                    byteBufBuffer = byteBuf;
                    byteBufBuffer.release();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        close();
        super.handlerRemoved(channelHandlerContext);
    }

    public boolean isWriting() {
        return this.state.get() == State.WRITING;
    }

    public void markClosed() {
        State state = this.state.get();
        State state2 = State.CLOSED;
        if (state != state2) {
            this.state.set(state2);
        }
    }

    public OutputStream outputStream() {
        return this.outputStream;
    }

    public PcapWriter pCapWriter() {
        return this.pCapWriter;
    }

    public void pause() {
        AtomicReference<State> atomicReference = this.state;
        State state = State.WRITING;
        State state2 = State.PAUSED;
        while (!atomicReference.compareAndSet(state, state2)) {
            if (atomicReference.get() != state) {
                bwm.w(this.state, "State must be 'STARTED' to pause but current state is: ");
                return;
            }
        }
    }

    public void resume() {
        AtomicReference<State> atomicReference = this.state;
        State state = State.PAUSED;
        State state2 = State.WRITING;
        while (!atomicReference.compareAndSet(state, state2)) {
            if (atomicReference.get() != state) {
                bwm.w(this.state, "State must be 'PAUSED' to resume but current state is: ");
                return;
            }
        }
    }

    public boolean sharedOutputStream() {
        return this.sharedOutputStream;
    }

    public State state() {
        return this.state.get();
    }

    public String toString() {
        return "PcapWriteHandler{captureZeroByte=" + this.captureZeroByte + ", writePcapGlobalHeader=" + this.writePcapGlobalHeader + ", sharedOutputStream=" + this.sharedOutputStream + ", sendSegmentNumber=" + this.sendSegmentNumber + ", receiveSegmentNumber=" + this.receiveSegmentNumber + ", channelType=" + this.channelType + ", initiatorAddr=" + this.initiatorAddr + ", handlerAddr=" + this.handlerAddr + ", isServerPipeline=" + this.isServerPipeline + ", state=" + this.state + CoreConstants.CURLY_RIGHT;
    }

    @Override // io.netty.channel.ChannelDuplexHandler, io.netty.channel.ChannelOutboundHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        if (this.state.get() == State.INIT) {
            initializeIfNecessary(channelHandlerContext);
        }
        if (this.state.get() == State.WRITING) {
            ChannelType channelType = this.channelType;
            if (channelType == ChannelType.TCP) {
                handleTCP(channelHandlerContext, obj, true);
            } else if (channelType == ChannelType.UDP) {
                handleUDP(channelHandlerContext, obj, true);
            } else {
                logDiscard();
            }
        }
        super.write(channelHandlerContext, obj, channelPromise);
    }

    public boolean writePcapGlobalHeader() {
        return this.writePcapGlobalHeader;
    }

    @Deprecated
    public PcapWriteHandler(OutputStream outputStream) {
        this(outputStream, false, true);
    }

    @Deprecated
    public PcapWriteHandler(OutputStream outputStream, boolean z, boolean z2) {
        this.logger = InternalLoggerFactory.getInstance((Class<?>) PcapWriteHandler.class);
        this.sendSegmentNumber = 1L;
        this.receiveSegmentNumber = 1L;
        this.state = new AtomicReference<>(State.INIT);
        this.outputStream = (OutputStream) ObjectUtil.checkNotNull(outputStream, "OutputStream");
        this.captureZeroByte = z;
        this.writePcapGlobalHeader = z2;
        this.sharedOutputStream = false;
    }
}
