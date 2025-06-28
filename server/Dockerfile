FROM harbor.portal.cmic:5443/app/centos7.9.2009jdk8u202tomcat9.0.98:v1
WORKDIR /usr
ENV JAVA_HOME=/usr/jdk
ENV JRE_HOME=$JAVA_HOME/jre
ENV CLASSPATH=.:$JAVA_HOME/lib/dt.jar:$JAVA_HOME/lib/tools.jar:$JRE_HOME/lib:$CLASSPATH
ENV PATH=/sbin:$JAVA_HOME/bin:$PATH
ENV TZ=Asia/Shanghai
ENV TZ=Asia/Shanghai LANG=C.UTF-8 LANGUAGE=C.UTF-8 LC_ALL=C.UTF-8

COPY --chown=yzkf:yzkf soundbridges-1.0.jar /usr/soundbridges.jar
USER yzkf

EXPOSE 8080
ENTRYPOINT ["/usr/bin/sh","-c","java -Dfile.encoding=utf8 -Djava.security.egd=file:/dev/./urandom -jar soundbridges.jar"]