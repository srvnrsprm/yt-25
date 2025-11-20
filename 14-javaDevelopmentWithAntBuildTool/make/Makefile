compile:
	javac Main.java

run: compile
	java Main

test-compile: compile
	javac TestMain.java

test: test-compile
	java junit.textui.TestRunner TestMain
