# Author: Ben Prishtina
# Purpose: Semester Project
# Class: CAP 6135 Malware and Software Vulnerability and Analysis

#Set up to use the gcc Linux C++ compiler
CCC=g++ 
DEBUG= -g -std=c++17
LDFLAGS= -lpthread 
CCFLAGS= $(DEBUG)
CFLAGS= -c -Wall
SOURCES=mainhttpd.cpp \
		httpd.cpp \
		url.cpp

OBJECTS=$(SOURCES:.cpp=.o)
EXEC = totallynotarat

all: $(SOURCES) $(EXEC)

$(EXEC): $(OBJECTS)
	$(CCC) $(CCFLAGS) *.o -o $@ $(LDFLAGS)

.cpp.o:
	$(CCC) $(CCFLAGS) $(CFLAGS) $< -o $@

clean:
	rm -rf *.o core totallynotarat uploads
