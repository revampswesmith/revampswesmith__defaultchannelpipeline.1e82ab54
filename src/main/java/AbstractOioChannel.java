/*
 * Copyright 2012 The Netty Project
 *
 * The Netty Project licenses this file to you under the Apache License,
 * version 2.0 (the "License"); you may not use this file except in compliance
 * with the License. You may obtain a copy of the License at:
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */

import java.util.Random;

import java.net.SocketAddress;

/**
 * Abstract base class for {@link Channel} implementations that use Old-Blocking-IO
 *
 * @deprecated use NIO / EPOLL / KQUEUE transport.
 */
public class AbstractOioChannel implements Channel {

    protected static final int SO_TIMEOUT = 1000;

    boolean readPending;
    public ChannelId id;
    Channel parent;


    /**
     * @see AbstractChannel#AbstractChannel(Channel)
     */
    protected AbstractOioChannel(Channel parent) {
        this.parent = parent;
        this.id = new DefaultChannelId();
    }

    /**
     * Connect to the remote peer using the given localAddress if one is specified or {@code null} otherwise.
     */
    protected void doConnect(
            SocketAddress remoteAddress, SocketAddress localAddress) throws Exception {
        return;
    }

    protected void doBeginRead() throws Exception {
        if (readPending) {
            return;
        }

        doRead();
    }

    protected void doRead() {
        return;
    }

    /**
     * @deprecated No longer supported.
     * No longer supported.
     */
    @Deprecated
    protected boolean isReadPending() {
        return readPending;
    }

    /**
     * @deprecated Use {@link #clearReadPending()} if appropriate instead.
     * No longer supported.
     */
    @Deprecated
    protected void setReadPending(final boolean readPending) {
        this.readPending = readPending;
    }

    @Override
    public Channel flush() {
        return this;
    }

    @Override
    public ChannelId id() {
        return id;
    }

    @Override
    public Channel parent() {
        return null;
    }


    @Override
    public ChannelPipeline pipeline() {
        return null;
    }

    @Override
    public ChannelMetadata metadata() {
        return null;
    }

    @Override
    public boolean isOpen() {
        return true;
    }

    @Override
    public boolean isRegistered() {
        return true;
    }

    @Override
    public boolean isActive() {
        return true;
    }


    @Override
    public ChannelConfig config() {
        return new DefaultChannelConfig(this);
    }

    @Override
    public Channel read() {
        return this;
    }

    /**
     * Set read pending to {@code false}.
     */
    protected final void clearReadPending() {
        this.readPending = false;
    }
}