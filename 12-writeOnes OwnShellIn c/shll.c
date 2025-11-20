#include <stdio.h>
#include <string.h>
#include <unistd.h>
#include <stdlib.h>
#include <wait.h>

int main() {
	char cmd_bffr[256];
	char *tmp;
	char *clargs[40];
	int n, returnval, i;

	while( 1 ) {
		for( i=0; i<40; i++ ) clargs[i] = "\0";
		memset( cmd_bffr, '\0', 256 );
		n = 1;	
		write( STDOUT_FILENO, "shell> ", 7 );
		read( STDIN_FILENO, cmd_bffr, 256 );
		if( strcmp( cmd_bffr, "exit\n" ) == 0 ) break;
		clargs[0] = strtok( cmd_bffr, " \n" );
		while( clargs[n] = strtok( NULL, " \n" ) ) n++;
		printf( "clargs[0] is %s\n", clargs[0] );

		switch( fork() ) {
			case 0:
				if( (execvp( clargs[0], &clargs[0] )) < 0 ) {
					perror( "Error in execvp-ing in the child process" );
					exit( 200 );
				}
			default:
				wait( &returnval );
				printf( "Exit status of command: %d\n", WEXITSTATUS( returnval ) );
		}
	}
}
