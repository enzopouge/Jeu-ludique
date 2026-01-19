pushd src
ijava compile Jeux.java
rm ../bin/ &> /dev/null
mv *.class ../bin/
popd $> /dev/null